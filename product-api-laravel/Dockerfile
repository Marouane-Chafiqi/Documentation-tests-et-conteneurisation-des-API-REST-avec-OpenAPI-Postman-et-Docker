FROM composer:2 AS build
RUN composer create-project laravel/laravel:^12.0 /app --no-interaction
WORKDIR /app
RUN composer require darkaonline/l5-swagger --ignore-platform-reqs
COPY overlay/ .
RUN composer install --no-dev --optimize-autoloader --ignore-platform-reqs \
 && php artisan l5-swagger:generate && rm -rf tests

FROM php:8.2-fpm-alpine
RUN apk add --no-cache nginx && docker-php-ext-install pdo_mysql
WORKDIR /var/www
COPY --from=build /app .
COPY docker/nginx.conf /etc/nginx/http.d/default.conf
RUN chown -R www-data:www-data storage bootstrap/cache
EXPOSE 80
CMD ["sh","-c","php-fpm -D && nginx -g 'daemon off;'"]
