package com.scw.scrowlifebackend.controller;

import com.scw.scrowlifebackend.dto.ArticleDto;
import com.scw.scrowlifebackend.entity.Response;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/article")
@RequiredArgsConstructor
@Slf4j
public class ArticleController {


    @GetMapping("/getList")
    public Response getList(@Valid ArticleDto.getList params) {

        return Response.success(null);
    }


}
