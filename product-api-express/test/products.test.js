const request = require('supertest');
const db = require('../src/db');
const app = require('../src/app');
describe('GET /api/products', () => {
  it('200 avec clé', async () => {
    db.query = async () => [[{ id: 1, name: 'x', price: 1 }]];
    await request(app).get('/api/products').set('Authorization', 'Bearer secret123').expect(200);
  });
  it('401 sans clé', () => request(app).get('/api/products').expect(401));
});
