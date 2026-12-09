package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public abstract class if8 {
    public static volatile byte a;
    public static final i5a b = new i5a((byte) 1);
    public static final i5a c = new i5a((byte) 0);
    public static volatile i5a d;
    public static final String[] e;

    static {
        String property;
        try {
            property = System.getProperty("slf4j.detectLoggerNameMismatch");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null) {
            property.equalsIgnoreCase("true");
        }
        e = new String[]{"2.0"};
    }

    public static ArrayList a() {
        ArrayList arrayList = new ArrayList();
        final ClassLoader classLoader = if8.class.getClassLoader();
        String property = System.getProperty("slf4j.provider");
        i5a i5aVar = null;
        if (property != null && !property.isEmpty()) {
            try {
                String str = "Attempting to load provider \"" + property + "\" specified via \"slf4j.provider\" system property";
                if (bjb.a(2) >= bjb.a(aad.b)) {
                    aad.b().println("SLF4J(I): ".concat(str));
                }
                i5aVar = (i5a) classLoader.loadClass(property).getConstructor(null).newInstance(null);
            } catch (ClassCastException e2) {
                aad.a("Specified SLF4JServiceProvider (" + property + ") does not implement SLF4JServiceProvider interface", e2);
            } catch (ClassNotFoundException e3) {
                e = e3;
                aad.a("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            } catch (IllegalAccessException e4) {
                e = e4;
                aad.a("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            } catch (InstantiationException e5) {
                e = e5;
                aad.a("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            } catch (NoSuchMethodException e6) {
                e = e6;
                aad.a("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            } catch (InvocationTargetException e7) {
                e = e7;
                aad.a("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            }
        }
        if (i5aVar != null) {
            arrayList.add(i5aVar);
            return arrayList;
        }
        Iterator it = (System.getSecurityManager() == null ? ServiceLoader.load(i5a.class, classLoader) : (ServiceLoader) AccessController.doPrivileged(new PrivilegedAction() { // from class: hf8
            @Override // java.security.PrivilegedAction
            public final Object run() {
                return ServiceLoader.load(i5a.class, classLoader);
            }
        })).iterator();
        while (it.hasNext()) {
            try {
                arrayList.add((i5a) it.next());
            } catch (ServiceConfigurationError e8) {
                aad.b().println("SLF4J(E): ".concat("A service provider failed to instantiate:\n" + e8.getMessage()));
            }
        }
        return arrayList;
    }

    public static lr6 b() {
        i5a i5aVar;
        if (a == 0) {
            synchronized (if8.class) {
                if (a == 0) {
                    a = (byte) 1;
                    d();
                }
            }
        }
        byte b2 = a;
        if (b2 == 1) {
            i5aVar = b;
        } else {
            if (b2 == 2) {
                ds.r("org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also https://www.slf4j.org/codes.html#unsuccessfulInit");
                return null;
            }
            if (b2 == 3) {
                i5aVar = d;
            } else {
                if (b2 != 4) {
                    ds.r("Unreachable code");
                    return null;
                }
                i5aVar = c;
            }
        }
        switch (i5aVar.a) {
            case 0:
                return (jy1) i5aVar.b;
            default:
                return (ifg) i5aVar.b;
        }
    }

    public static ff8 c(String str) {
        return b().d(str);
    }

    public static final void d() {
        try {
            ArrayList arrayListA = a();
            h(arrayListA);
            if (arrayListA.isEmpty()) {
                a = (byte) 4;
                aad.c("No SLF4J providers were found.");
                aad.c("Defaulting to no-operation (NOP) logger implementation");
                aad.c("See https://www.slf4j.org/codes.html#noProviders for further details.");
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                try {
                    ClassLoader classLoader = if8.class.getClassLoader();
                    Enumeration<URL> systemResources = classLoader == null ? ClassLoader.getSystemResources("org/slf4j/impl/StaticLoggerBinder.class") : classLoader.getResources("org/slf4j/impl/StaticLoggerBinder.class");
                    while (systemResources.hasMoreElements()) {
                        linkedHashSet.add(systemResources.nextElement());
                    }
                } catch (IOException e2) {
                    aad.a("Error getting resources from path", e2);
                }
                g(linkedHashSet);
            } else {
                d = (i5a) arrayListA.get(0);
                d.getClass();
                d.getClass();
                a = (byte) 3;
                f(arrayListA);
            }
            e();
            if (a == 3) {
                try {
                    switch (d.a) {
                        case 0:
                            boolean z = false;
                            for (String str : e) {
                                if ("2.0.99".startsWith(str)) {
                                    z = true;
                                }
                            }
                            if (z) {
                                return;
                            }
                            aad.c("The requested version 2.0.99 by your slf4j provider is not compatible with " + Arrays.asList(e).toString());
                            aad.c("See https://www.slf4j.org/codes.html#version_mismatch for further details.");
                            return;
                        default:
                            throw new UnsupportedOperationException();
                    }
                } catch (Throwable th) {
                    aad.a("Unexpected problem occurred during version sanity check", th);
                }
            }
        } catch (Exception e3) {
            a = (byte) 2;
            aad.a("Failed to instantiate SLF4J LoggerFactory", e3);
            throw new IllegalStateException("Unexpected initialization failure", e3);
        }
    }

    public static void e() {
        i5a i5aVar = b;
        synchronized (i5aVar) {
            ((ifg) i5aVar.b).q = true;
            ArrayList arrayList = new ArrayList(((ifg) i5aVar.b).t.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                hfg hfgVar = (hfg) obj;
                hfgVar.q(c(hfgVar.l()));
            }
        }
        LinkedBlockingQueue linkedBlockingQueue = ((ifg) b.b).u;
        int size2 = linkedBlockingQueue.size();
        ArrayList arrayList2 = new ArrayList(128);
        int i2 = 0;
        while (linkedBlockingQueue.drainTo(arrayList2, 128) != 0) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                jfg jfgVar = (jfg) obj2;
                if (jfgVar != null) {
                    hfg hfgVarB = jfgVar.b();
                    String strL = hfgVarB.l();
                    if (hfgVarB.o()) {
                        ds.r("Delegate logger cannot be null at this state.");
                        return;
                    } else if (!hfgVarB.n()) {
                        if (!hfgVarB.m()) {
                            aad.c(strL);
                        } else if (hfgVarB.j(jfgVar.a())) {
                            hfgVarB.p(jfgVar);
                        }
                    }
                }
                int i4 = i2 + 1;
                if (i2 == 0) {
                    if (jfgVar.b().m()) {
                        aad.c("A number (" + size2 + ") of logging calls during the initialization phase have been intercepted and are");
                        aad.c("now being replayed. These are subject to the filtering rules of the underlying logging system.");
                        aad.c("See also https://www.slf4j.org/codes.html#replay");
                    } else if (!jfgVar.b().n()) {
                        aad.c("The following set of substitute loggers may have been accessed");
                        aad.c("during the initialization phase. Logging calls during this");
                        aad.c("phase were not honored. However, subsequent logging calls to these");
                        aad.c("loggers will work as normally expected.");
                        aad.c("See also https://www.slf4j.org/codes.html#substituteLogger");
                    }
                }
                i2 = i4;
            }
            arrayList2.clear();
        }
        ifg ifgVar = (ifg) b.b;
        ifgVar.t.clear();
        ifgVar.u.clear();
    }

    public static void f(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            ds.r("No providers were found which is impossible after successful initialization.");
            return;
        }
        if (arrayList.size() > 1) {
            String str = "Actual provider is of type [" + arrayList.get(0) + "]";
            if (bjb.a(2) >= bjb.a(aad.b)) {
                aad.b().println("SLF4J(I): ".concat(str));
                return;
            }
            return;
        }
        String str2 = "Connected with provider of type [" + ((i5a) arrayList.get(0)).getClass().getName() + "]";
        int i = aad.a;
        if (bjb.a(1) >= bjb.a(aad.b)) {
            aad.b().println("SLF4J(D): ".concat(str2));
        }
    }

    public static void g(LinkedHashSet linkedHashSet) {
        if (linkedHashSet.isEmpty()) {
            return;
        }
        aad.c("Class path contains SLF4J bindings targeting slf4j-api versions 1.7.x or earlier.");
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            aad.c("Ignoring binding found at [" + ((URL) it.next()) + "]");
        }
        aad.c("See https://www.slf4j.org/codes.html#ignoredBindings for an explanation.");
    }

    public static void h(ArrayList arrayList) {
        if (arrayList.size() > 1) {
            aad.c("Class path contains multiple SLF4J providers.");
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                aad.c("Found provider [" + ((i5a) obj) + "]");
            }
            aad.c("See https://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }
}
