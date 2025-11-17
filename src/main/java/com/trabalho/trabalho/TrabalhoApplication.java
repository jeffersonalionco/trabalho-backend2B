package com.trabalho.trabalho;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Sistema de Comanda de Restaurante
 * 
 * Desenvolvido por: Jefferson Alinco
 * Instituição: Universidade Paranaense - Unipar
 * Trabalho Acadêmico
 * 
 * @author Jefferson Alinco
 * @version 1.0.0
 */
@SpringBootApplication
@EnableScheduling
public class TrabalhoApplication {

	public static void main(String[] args) {
		SpringApplication.run(TrabalhoApplication.class, args);
	}

}
