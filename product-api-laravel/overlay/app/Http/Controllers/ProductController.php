<?php
namespace App\Http\Controllers;
use App\Models\Product;
use Illuminate\Http\Request;
use OpenApi\Attributes as OA;

#[OA\Info(version: '1.0', title: 'Product API – Laravel')]
#[OA\SecurityScheme(securityScheme: 'bearer', type: 'http', scheme: 'bearer')]
class ProductController {
    #[OA\Get(path: '/api/products', summary: 'Liste des produits', security: [['bearer' => []]],
        responses: [new OA\Response(response: 200, description: 'Succès')])]
    public function index() { return Product::all(); }

    #[OA\Post(path: '/api/products', summary: 'Créer un produit', security: [['bearer' => []]],
        responses: [new OA\Response(response: 201, description: 'Créé'), new OA\Response(response: 422, description: 'Invalide')])]
    public function store(Request $r) {
        return response()->json(Product::create($r->validate(['name' => 'required|string', 'price' => 'required|numeric|min:0'])), 201);
    }

    #[OA\Patch(path: '/api/products/{id}/price', summary: 'Modifier le prix', security: [['bearer' => []]],
        parameters: [new OA\Parameter(name: 'id', in: 'path', required: true, schema: new OA\Schema(type: 'integer'))],
        responses: [new OA\Response(response: 200, description: 'OK'), new OA\Response(response: 404, description: 'Introuvable')])]
    public function price(Request $r, int $id) {
        $p = Product::findOrFail($id);
        $p->update($r->validate(['price' => 'required|numeric|min:0']));
        return $p;
    }
}
