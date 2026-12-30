package com.valoria.backend.dto;

import java.util.List;

public record ListaMisionesResponse(List<MisionResponse> pendientes, List<MisionResponse> completadas) {
}
