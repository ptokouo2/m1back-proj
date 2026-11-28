package org.etud.m1back.fedcorpcan.web;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.transaction.Transactional;

@RestController
@RequestMapping("/regimes-leg")
@Transactional
@CrossOrigin(origins = {"http://localhost:8084"})
public class RegLegCtrl {

}
