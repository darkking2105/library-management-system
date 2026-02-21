// ================================================================
// CONCEPT: AngularJS — module, controller, two-way data binding (ng-model)
// CONCEPT: Routing — ngRoute, $routeProvider.when(), ng-view
// CONCEPT: API Integration — $http.get / $http.post to REST backend
// ================================================================

angular.module('libraryApp', ['ngRoute'])
  .config(function ($routeProvider) {
    $routeProvider
      .when('/', {
        templateUrl: 'views/home.html',
        controller: 'HomeController'
      })
      .when('/books', {
        templateUrl: 'views/books.html',
        controller: 'BooksController'
      })
      .otherwise({ redirectTo: '/' });
  })
  .controller('HomeController', function ($scope) {
    // Two-Way Data Binding: change $scope.message in controller or in view (ng-model)
    $scope.message = 'Welcome to the Library.';
  })
  .controller('BooksController', function ($scope, $http) {
    var api = '/api/books';
    $scope.books = [];
    $scope.newBook = { title: '', author: '', isbn: '', category: 'Fiction' };

    $scope.loadBooks = function () {
      $http.get(api).then(function (res) {
        $scope.books = res.data;
      });
    };
    $scope.loadBooks();

    $scope.addBook = function () {
      $http.post(api, $scope.newBook).then(function () {
        $scope.loadBooks();
        $scope.newBook = { title: '', author: '', isbn: '', category: 'Fiction' };
      });
    };
  });
