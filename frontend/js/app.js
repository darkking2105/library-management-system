// Backend API URL — must match server.port in application.yaml (e.g. 8084)
var API_BASE = 'http://localhost:8084';

angular.module('libraryApp', ['ngRoute'])
  .factory('Auth', function () {
    var token, role, refId;
    return {
      getToken: function () { return token || localStorage.getItem('token'); },
      getRole: function () { return role || localStorage.getItem('role'); },
      getRefId: function () { return refId != null ? refId : localStorage.getItem('refId'); },
      setAuth: function (t, r, rId) {
        token = t; role = r; refId = rId;
        if (t) { localStorage.setItem('token', t); localStorage.setItem('role', r); localStorage.setItem('refId', rId || ''); }
      },
      logout: function () {
        token = role = refId = null;
        localStorage.removeItem('token'); localStorage.removeItem('role'); localStorage.removeItem('refId');
      },
      isLoggedIn: function () { return !!this.getToken(); }
    };
  })
  .config(function ($routeProvider, $httpProvider) {
    $httpProvider.defaults.headers.post['Content-Type'] = 'application/json';
    $httpProvider.defaults.headers.put['Content-Type'] = 'application/json';
    $httpProvider.defaults.headers.common['Accept'] = 'application/json';
    $httpProvider.interceptors.push(function (Auth) {
      return {
        request: function (config) {
          var t = Auth.getToken();
          if (t) config.headers.Authorization = 'Bearer ' + t;
          return config;
        }
      };
    });
    $routeProvider
      .when('/', { templateUrl: 'views/home.html', controller: 'HomeController' })
      .when('/login', { templateUrl: 'views/login.html', controller: 'LoginController' })
      .when('/books', { templateUrl: 'views/books.html', controller: 'BooksController' })
      .when('/students', { templateUrl: 'views/students.html', controller: 'StudentsController' })
      .when('/borrows', { templateUrl: 'views/borrows.html', controller: 'BorrowsController' })
      .when('/admin/dashboard', { templateUrl: 'views/admin-dashboard.html', controller: 'AdminDashboardController' })
      .when('/librarian/speculation', { templateUrl: 'views/librarian-speculation.html', controller: 'LibrarianSpeculationController' })
      .when('/student/dashboard', { templateUrl: 'views/student-dashboard.html', controller: 'StudentDashboardController' })
      .otherwise({ redirectTo: '/' });
  })
  .run(function ($rootScope, $location, Auth) {
    $rootScope.isActive = function (path) {
      return $location.path() === path || ($location.path() === '' && path === '/');
    };
    $rootScope.auth = Auth;
    $rootScope.logout = function () { Auth.logout(); $location.path('/'); };
  })
  .controller('LoginController', function ($scope, $http, $location, Auth) {
    $scope.credentials = { email: '', password: '' };
    $scope.loginError = '';
    $scope.loginLoading = false;
    $scope.login = function () {
      $scope.loginError = '';
      $scope.loginLoading = true;
      $http.post(API_BASE + '/api/auth/login', $scope.credentials).then(function (r) {
        $scope.loginLoading = false;
        var d = r.data;
        if (!d || !d.token) {
          $scope.loginError = 'Invalid response from server.';
          return;
        }
        Auth.setAuth(d.token, d.role, d.referenceId);
        if (d.role === 'ADMIN') $location.path('/admin/dashboard');
        else if (d.role === 'LIBRARIAN') $location.path('/librarian/speculation');
        else if (d.role === 'STUDENT') $location.path('/student/dashboard');
        else $location.path('/');
      }).catch(function (err) {
        $scope.loginLoading = false;
        if (!err.status || err.status === 0 || err.status === -1) {
          $scope.loginError = 'Cannot reach server at ' + API_BASE + '. Is the backend running?';
        } else if (err.status === 401) {
          $scope.loginError = 'Invalid email or password.';
        } else {
          $scope.loginError = 'Login failed (status ' + (err.status || '') + ').';
        }
      });
    };
    $scope.seedUsers = function () {
      $http.post(API_BASE + '/api/auth/seed').then(function () {
        $scope.loginError = '';
        alert('Default users created. Try logging in with admin@library.com / admin123');
      }).catch(function () {
        alert('Seed failed. Is the backend running at ' + API_BASE + '?');
      });
    };
  })
  .controller('AdminDashboardController', function ($scope, $http, Auth) {
    $scope.dashboard = null;
    $scope.apiError = '';
    $http.get(API_BASE + '/api/admin/dashboard').then(function (r) {
      $scope.dashboard = r.data;
      $scope.apiError = null;
    }).catch(function (e) {
      $scope.apiError = e.status === 403 ? 'Admin only.' : 'Failed to load dashboard.';
    });
  })
  .controller('LibrarianSpeculationController', function ($scope, $http, Auth) {
    $scope.books = [];
    $scope.apiError = '';
    $http.get(API_BASE + '/api/books').then(function (r) {
      $scope.books = r.data;
      $scope.apiError = null;
    }).catch(function (e) {
      $scope.apiError = e.status === 403 ? 'Librarian only.' : 'Failed to load books.';
    });
    $scope.toggleSpeculation = function (book) {
      var newVal = !book.referenceOnly;
      $http.put(API_BASE + '/api/librarian/books/' + book.id + '/speculation', { referenceOnly: newVal }).then(function (r) {
        book.referenceOnly = r.data.referenceOnly;
      }).catch(function () { alert('Failed to update.'); });
    };
  })
  .controller('StudentDashboardController', function ($scope, $http, Auth) {
    $scope.myBorrows = [];
    $scope.passInfo = null;
    $scope.passError = '';
    $scope.newArrivals = [];
    $scope.apiError = '';
    $http.get(API_BASE + '/api/students/me/borrows').then(function (r) {
      $scope.myBorrows = r.data;
      $scope.apiError = null;
    }).catch(function (e) {
      $scope.apiError = e.status === 403 ? 'Student only.' : 'Failed to load borrows.';
    });
    $http.get(API_BASE + '/api/students/me/pass').then(function (r) {
      $scope.passInfo = r.data;
    }).catch(function () { $scope.passError = 'Could not load pass info.'; });
    $http.get(API_BASE + '/api/books/new-arrivals').then(function (r) {
      $scope.newArrivals = r.data;
    });
  })
  .controller('HomeController', function ($scope) {
    $scope.message = 'Welcome to the Library.';
  })
  .controller('BooksController', function ($scope, $http) {
    var api = API_BASE + '/api/books';
    $scope.books = [];
    $scope.newBook = { title: '', author: '', isbn: '', category: 'Fiction' };

    $scope.loadBooks = function () {
      $http.get(api).then(function (res) {
        $scope.books = res.data;
        $scope.apiError = null;
      }).catch(function (err) {
        $scope.apiError = 'Backend not reachable. Start Spring Boot on ' + API_BASE;
      });
    };
    $scope.loadBooks();

    $scope.addBook = function () {
      $http.post(api, $scope.newBook).then(function () {
        $scope.loadBooks();
        $scope.newBook = { title: '', author: '', isbn: '', category: 'Fiction' };
      }).catch(function (err) {
        alert('Could not add book. Is the backend running at ' + API_BASE + '?');
      });
    };
  })
  .controller('StudentsController', function ($scope, $http) {
    var api = API_BASE + '/api/students';
    $scope.students = [];
    $scope.newStudent = { name: '', email: '', studentId: '', department: '' };

    $scope.loadStudents = function () {
      $http.get(api).then(function (res) {
        $scope.students = res.data;
        $scope.apiError = null;
      }).catch(function (err) {
        $scope.apiError = 'Backend not reachable. Start Spring Boot on ' + API_BASE;
      });
    };
    $scope.loadStudents();

    $scope.addStudent = function () {
      $http.post(api, $scope.newStudent).then(function () {
        $scope.loadStudents();
        $scope.newStudent = { name: '', email: '', studentId: '', department: '' };
      }).catch(function (err) {
        alert('Could not add student. Is the backend running at ' + API_BASE + '?');
      });
    };

    $scope.deleteStudent = function (id) {
      if (confirm('Delete this student?')) {
        $http.delete(api + '/' + id).then(function () {
          $scope.loadStudents();
        }).catch(function (err) {
          alert('Could not delete. Check backend at ' + API_BASE);
        });
      }
    };
  })
  .controller('BorrowsController', function ($scope, $http) {
    var booksApi = API_BASE + '/api/books';
    var studentsApi = API_BASE + '/api/students';
    var borrowsApi = API_BASE + '/api/borrows';

    $scope.books = [];
    $scope.students = [];
    $scope.borrows = [];
    $scope.borrowForm = { studentId: '', isbn: '' };
    $scope.borrowMessage = '';
    $scope.borrowSuccess = false;

    function loadAll() {
      $http.get(booksApi).then(function (r) { $scope.books = r.data; }).catch(function () { $scope.apiError = 'Backend not reachable at ' + API_BASE; });
      $http.get(studentsApi).then(function (r) { $scope.students = r.data; }).catch(function () { $scope.apiError = 'Backend not reachable at ' + API_BASE; });
      $http.get(borrowsApi).then(function (r) {
        $scope.borrows = r.data;
        $scope.apiError = null;
      }).catch(function () { $scope.apiError = 'Backend not reachable at ' + API_BASE; });
    }
    loadAll();

    $scope.loadBorrows = function () {
      $http.get(borrowsApi).then(function (r) { $scope.borrows = r.data; });
    };

    $scope.borrowBook = function () {
      var studentId = $scope.borrowForm.studentId ? parseInt($scope.borrowForm.studentId, 10) : null;
      var isbn = $scope.borrowForm.isbn;
      if (!studentId || !isbn) return;
      $scope.borrowMessage = '';
      $http.post(borrowsApi, { studentId: studentId, isbn: isbn }).then(function (res) {
        $scope.borrowSuccess = true;
        $scope.borrowMessage = 'Book borrowed successfully. Due: ' + (res.data.dueDate || '');
        $scope.borrowForm = { studentId: '', isbn: '' };
        loadAll();
      }).catch(function (err) {
        $scope.borrowSuccess = false;
        $scope.borrowMessage = err.status === 400 ? 'Invalid student or book. Check that both exist.' : 'Could not borrow. Is the backend running?';
      });
    };

    $scope.returnBook = function (id) {
      $http.put(borrowsApi + '/' + id + '/return').then(function () {
        $scope.loadBorrows();
      }).catch(function () {
        alert('Could not return book.');
      });
    };
  });
