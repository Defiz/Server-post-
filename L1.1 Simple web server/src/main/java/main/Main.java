package main;

import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.servlet.ServletContextHandler;
import org.eclipse.jetty.servlet.ServletHolder;
import servlets.MirrorServler;
import servlets.SignInServlet;
import servlets.SignUpServlet;

import java.util.logging.*;


public class Main {
    public static void main(String[] args) throws Exception {
        MirrorServler mirrorServler = new MirrorServler();
        ServletContextHandler context = new ServletContextHandler(ServletContextHandler.SESSIONS);
        context.addServlet(new ServletHolder(mirrorServler), "/mirror");
        SignInServlet signInServlet = new SignInServlet();
        context.addServlet(new ServletHolder(signInServlet), "/signIn");
        SignUpServlet signUpServlet = new SignUpServlet();
        context.addServlet(new ServletHolder(signUpServlet), "/signUp");
        Server server = new Server(8080);
        server.setHandler(context);
        server.start();
        Logger.getGlobal().info("Server started");
        Logger.getGlobal().info("http://localhost:8080/signIn");
        Logger.getGlobal().info("http://localhost:8080/signUp");
        server.join();
    }
}
