package com.tienda.magica;

import org.apache.velocity.Template;
import org.apache.velocity.VelocityContext;
import org.apache.velocity.app.VelocityEngine;
import org.apache.velocity.runtime.RuntimeConstants;
import org.apache.velocity.runtime.resource.loader.ClasspathResourceLoader;

import java.io.FileWriter;
import java.io.StringWriter;
import java.io.Writer;

public class CodeGenerator {
    public static void main(String[] args) throws Exception {
        // Paso Interno 1: Inicia el motor de Velocity (como encender un auto)
        VelocityEngine ve = new VelocityEngine();
        ve.setProperty(RuntimeConstants.RESOURCE_LOADER, "classpath");
        ve.setProperty("classpath.resource.loader.class", ClasspathResourceLoader.class.getName());
        ve.init();

        // Paso Interno 2: Carga la plantilla desde resources (como abrir la receta)
        Template template = ve.getTemplate("templates/ProductDto.vm");

        // Paso Interno 3: Crea un "bolso" con datos dinámicos (contexto)
        VelocityContext context = new VelocityContext();
        context.put("className", "ProductDto"); // Reemplaza ${className}
        context.put("attributeName", "name"); // Reemplaza ${attributeName}
        context.put("attributeNameCapitalized", "Name"); // Capitalizado manual; en avanzado, usa código para auto-capitalizar

        // Paso Interno 4: Mezcla plantilla + datos en un string temporal
        StringWriter writer = new StringWriter();
        template.merge(context, writer);

        // Paso Interno 5: Escribe el resultado en un archivo Java nuevo
        try (Writer fileWriter = new FileWriter("src/main/java/com/tienda/dto/ProductDto.java")) {
            fileWriter.write(writer.toString());
        }

        // Mensaje de éxito
        System.out.println("¡DTO generado exitosamente! Mira en src/main/java/com/tienda/dto/");
    }
}