package it.exolab.progetto_finale_java.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

//Dice a Spring che la classe contiene configurazioni da applicare
@Configuration
public class WebConfig implements WebMvcConfigurer {    //WebMvcConfigurer è un'interfaccia che mette a disposizione il metodo addInterceptors(), con cui si registrano gli interceptor (qui ControlloAdmin e ControlloCliente, che intercettano le richieste prima che arrivino al controller) 
   
    @Autowired  //ControlloAdmin viene iniettato in WebConfig (il controllo per admin)
    private ControlloAdmin controlloAdmin;


    @Autowired  //ControlloCliente viene iniettato in WebConfig (il controllo per chi ha fatto il login)
    private ControlloCliente controlloCliente;

    @Override
    public void addInterceptors(InterceptorRegistry registry){
        //Attiva ControlloAdmin su tutti gli indirizzi che iniziano con /api/admin
        //in questo modo, tutte le richieste a questi indirizzi vengono controllate prima di arrivare al controller
        registry.addInterceptor(controlloAdmin).addPathPatterns("/api/admin/**"); //** = tutto quello che viene dopo


        //Attiva ControlloCliente su tutti gli indirizzi che iniziano con /api/cliente
        //in questo modo, tutte le richieste a questi indirizzi vengono controllate prima di arrivare al controller
        registry.addInterceptor(controlloCliente).addPathPatterns("/api/cliente/**"); //** = tutto quello che viene dopo 

    }

}
