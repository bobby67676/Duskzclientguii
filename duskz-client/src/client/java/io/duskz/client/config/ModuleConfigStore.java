package io.duskz.client.config;

import io.duskz.client.DuskZClientEntrypoint;
import io.duskz.client.module.DuskModule;
import net.fabricmc.loader.api.FabricLoader;
import java.io.*;
import java.nio.file.*;
import java.util.Properties;

/** Small, version-tolerant module state store. */
public final class ModuleConfigStore {
    private static final Path FILE=FabricLoader.getInstance().getConfigDir().resolve("duskz/modules.properties");
    private ModuleConfigStore(){}
    public static void load(){
        if(!Files.isRegularFile(FILE)) return;
        Properties p=new Properties();
        try(InputStream in=Files.newInputStream(FILE)){p.load(in);}
        catch(IOException e){DuskZClientEntrypoint.LOGGER.warn("Could not load DuskZ config",e);return;}
        for(DuskModule m:DuskZClientEntrypoint.MODULES.all()){
            String enabled=p.getProperty(m.id()+".enabled");
            String key=p.getProperty(m.id()+".key");
            if(enabled!=null)m.setEnabled(Boolean.parseBoolean(enabled));
            if(key!=null)try{m.keyCode(Integer.parseInt(key));}catch(NumberFormatException ignored){}
        }
    }
    public static void save(){
        Properties p=new Properties();
        for(DuskModule m:DuskZClientEntrypoint.MODULES.all()){
            p.setProperty(m.id()+".enabled",Boolean.toString(m.enabled()));
            p.setProperty(m.id()+".key",Integer.toString(m.keyCode()));
        }
        try{Files.createDirectories(FILE.getParent());try(OutputStream out=Files.newOutputStream(FILE)){p.store(out,"DuskZ Client module settings");}}
        catch(IOException e){DuskZClientEntrypoint.LOGGER.warn("Could not save DuskZ config",e);}
    }
}
