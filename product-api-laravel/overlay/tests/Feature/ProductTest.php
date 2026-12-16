<?php
namespace Tests\Feature;
use Tests\TestCase;
class ProductTest extends TestCase {
    public function test_requires_key() { $this->getJson('/api/products')->assertStatus(401); }
}
