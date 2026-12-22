package com.saturnotecnology.control.app.apis.ingresos.service;

import java.util.List;

public record Pagination<T>(Long total_registros, int total_paginas, int page_actual, int limit, List<T> list){}
