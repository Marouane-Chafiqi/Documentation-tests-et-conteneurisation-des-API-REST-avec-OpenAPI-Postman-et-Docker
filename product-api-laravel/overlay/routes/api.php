<?php
use App\Http\Controllers\ProductController;
use Illuminate\Support\Facades\Route;

$auth = function ($request, $next) {
    abort_unless($request->bearerToken() === env('API_KEY', 'secret123'), 401);
    return $next($request);
};
Route::middleware($auth)->group(function () {
    Route::get('/products', [ProductController::class, 'index']);
    Route::post('/products', [ProductController::class, 'store']);
    Route::patch('/products/{id}/price', [ProductController::class, 'price']);
});
