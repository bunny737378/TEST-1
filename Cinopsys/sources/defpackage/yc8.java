package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class yc8 {
    public static final egc a;

    static {
        Object acdVar;
        try {
            ClassLoader classLoader = cnd.class.getClassLoader();
            classLoader.getClass();
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalSavedStateRegistryOwner", null);
            Annotation[] annotations = method.getAnnotations();
            annotations.getClass();
            int length = annotations.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    Object objInvoke = method.invoke(null, null);
                    if (objInvoke instanceof egc) {
                        acdVar = (egc) objInvoke;
                        break;
                    }
                } else if (!(annotations[i] instanceof g14)) {
                    i++;
                }
                acdVar = null;
                break;
            }
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        egc zk4Var = (egc) (acdVar instanceof acd ? null : acdVar);
        if (zk4Var == null) {
            zk4Var = new zk4(new za7((byte) 13), (byte) 1);
        }
        a = zk4Var;
    }
}
