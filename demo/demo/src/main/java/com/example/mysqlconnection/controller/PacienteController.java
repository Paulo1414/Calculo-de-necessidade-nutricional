package com.example.mysqlconnection.controller;

import com.example.mysqlconnection.model.Paciente;
import com.example.mysqlconnection.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
public class PacienteController {


    @Autowired
    private PacienteService pacienteService;

    //recupera a view da pagina inicial
    @GetMapping("/")
    public String viewHomePage(Model model) {

        //mostra uma lista de pacientes usando informações da service
        List<Paciente> listaPacientes = pacienteService.listAll();
        model.addAttribute("listaPacientes", listaPacientes);
        //pagina onde isso vai aparecer
        return "index";
    }

        //mapa para pagina novo paciente
        @GetMapping("/new")
    public String newPaciente(Model model) {
        //cria um novo objeto paciente utilizando a classe model
        Paciente paciente = new Paciente();
        model.addAttribute("paciente", paciente);

        return "novoPaciente";
        }








        //anotation para salvar o paciente utilizando o modelAtribute
        @PostMapping("/save")
    public String savePaciente(@ModelAttribute("paciente") Paciente paciente) {
       //criei variaveis para pacientes com certa faixa de idade
        double seteMeses = 0.7;
        double quatroMeses = 0.4;

            //recuperei com get informações da variavel paciente da model e atribui eles
            //em variaveis
            double altura = paciente.getAltura();
            double peso = paciente.getPeso();
            double idade = paciente.getIdade();
            double caf = paciente.getCAF();

            String genero = paciente.getGenero();

            //if verifica se variavei altura recebeu uma string vazia
            if ("".equals(altura)) {
                //se sim msg em um println dizendo que o calculo não é permitido
                System.out.println("calculo não permitido");
                //volta para pagina inicial sem salvar nada
                return "redirect:/";

                /* if comparando se idade é maior que 18
                nesse programa para cada faixa de idade é feito
                um calculo diferente */
            } else if (idade > 18) {
                if ("Masculino".equals(genero)) {

                    double I = (double) (9.53 * idade);
                    double P = (double) (15.91 * peso);
                    double E = (double) (539.6 * altura);
                    double calculoCalorico = Math.round((double) 662 - I + caf * (P + E));

                    paciente.setCalculoCalorico(calculoCalorico);

                    double resultado = Math.round(peso / (altura * altura));
                    paciente.setResultado(resultado);
                    System.out.println(resultado);
                    pacienteService.save(paciente);

                    return "redirect:/";


                }/* verifica se o paciente é do genero feminino por que isso tambem leva a um calculo
                diferente */
                if ("Feminino".equals(genero)) {

                    double I = (double) (6.91 * idade);
                    double P = (double) (9.36 * peso);
                    double E = (double) (726 * altura);
                    double calculoCalorico = Math.round((double) 354 - I + caf * (P + E));

                    paciente.setCalculoCalorico(calculoCalorico);

                    double resultado = Math.round(peso / (altura * altura));
                    paciente.setResultado(resultado);
                    System.out.println(resultado);
                    pacienteService.save(paciente);

                    return "redirect:/";

                }
            } else if (idade >= 9 && idade <= 18) {
                if ("Masculino".equals(genero)) {

                    double I = (double) (61.90 * idade);
                    double P = (double) (26.70 * peso);
                    double E = (double) (903 * altura);
                    double calculoCalorico = Math.round((double) 88.50 - I + caf * (P + E)) + 25;

                    paciente.setCalculoCalorico(calculoCalorico);

                    double resultado = Math.round(peso / (altura * altura));
                    paciente.setResultado(resultado);
                    System.out.println(resultado);
                    pacienteService.save(paciente);

                    return "redirect:/";

                }
                if ("Feminino".equals(genero)) {

                    double I = (double) (30.80 * idade);
                    double P = (double) (10 * peso);
                    double E = (double) (934 * altura);
                    double calculoCalorico = Math.round((double) 135.30 - I + caf * (P + E)) + 25;

                    paciente.setCalculoCalorico(calculoCalorico);

                    double resultado = Math.round(peso / (altura * altura));
                    paciente.setResultado(resultado);
                    System.out.println(resultado);
                    pacienteService.save(paciente);

                    return "redirect:/";


                }
            }
            else if (idade >= 3 && idade <= 8) {
                if ("Masculino".equals(genero)) {

                    double I = (double) (61.90 * idade);
                    double P = (double) (26.70 * peso);
                    double E = (double) (903 * altura);
                    double calculoCalorico = Math.round((double) 88.50 - I + caf * (P + E)) + 25;

                    paciente.setCalculoCalorico(calculoCalorico);

                    double resultado = Math.round(peso / (altura * altura));
                    paciente.setResultado(resultado);
                    System.out.println(resultado);
                    pacienteService.save(paciente);

                    return "redirect:/";

                }
                if ("Feminino".equals(genero)) {

                    double I = (double) (30.80 * idade);
                    double P = (double) (10 * peso);
                    double E = (double) (934 * altura);
                    double calculoCalorico = Math.round((double) 135.30 - I + caf * (P + E)) + 20;

                    paciente.setCalculoCalorico(calculoCalorico);

                    double resultado = Math.round(peso / (altura * altura));
                    paciente.setResultado(resultado);
                    System.out.println(resultado);
                    pacienteService.save(paciente);

                    return "redirect:/";


                }
            }
            else if (idade >= seteMeses && idade <= 1) {

                    double calculoCalorico = Math.round((double) (89*peso) - 100 + 22);

                    paciente.setCalculoCalorico(calculoCalorico);

                    double resultado = Math.round(peso / (altura * altura));
                    paciente.setResultado(resultado);
                    System.out.println(resultado);
                    pacienteService.save(paciente);

                    return "redirect:/";

                }
            else if (idade >= 1 && idade <= 3) {

                double calculoCalorico = Math.round((double) (89*peso) - 100 + 20);

                paciente.setCalculoCalorico(calculoCalorico);

                double resultado = Math.round(peso / (altura * altura));
                paciente.setResultado(resultado);
                System.out.println(resultado);
                pacienteService.save(paciente);

                return "redirect:/";

            }
            else if (idade < seteMeses && idade >= quatroMeses) {

                double calculoCalorico = Math.round((double) (89*peso) - 100 + 56);

                paciente.setCalculoCalorico(calculoCalorico);

                double resultado = Math.round(peso / (altura * altura));
                paciente.setResultado(resultado);
                System.out.println(resultado);
                pacienteService.save(paciente);

                return "redirect:/";

            }
            else if (idade < quatroMeses) {

                double calculoCalorico = Math.round((double) (89*peso) - 100 + 175);

                paciente.setCalculoCalorico(calculoCalorico);

                double resultado = Math.round(peso / (altura * altura));
                paciente.setResultado(resultado);
                System.out.println(resultado);
                pacienteService.save(paciente);

                return "redirect:/";

            }




            return "redirect:/";
            }


    /* função utiliza a classe ModelAndView para recuperar o objeto 
    paciente cadastrado */
    @GetMapping("/edit/{id}")
    public ModelAndView editPaciente(@PathVariable(name = "id")Long id) {
        ModelAndView mav = new ModelAndView("editarPaciente");
        Paciente paciente = pacienteService.getById(id);
        mav.addObject("paciente", paciente);


        return mav;

    }



    /* função que deleta paciente por ID */
    @GetMapping("/delete/{id}")
    public String deletePaciente(@PathVariable(name = "id")Long id){
    pacienteService.delete(id);
    return "redirect:/";
    }
}
