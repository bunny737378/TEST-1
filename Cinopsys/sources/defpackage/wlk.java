package defpackage;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public abstract class wlk {
    public static final xlk a;

    static {
        xlk xlkVar;
        try {
            xlkVar = bmk.a;
        } catch (NoClassDefFoundError unused) {
            xlkVar = null;
        }
        if (xlkVar == null) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 3; i++) {
                String str = xlk.a[i];
                try {
                    xlkVar = (xlk) Class.forName(str).getConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    th = th;
                    sb.append('\n');
                    sb.append(str);
                    sb.append(": ");
                    if (th instanceof InvocationTargetException) {
                        th = th.getCause();
                    }
                    sb.append(th);
                }
            }
            throw new IllegalStateException(sb.insert(0, "No logging platforms found:").toString());
        }
        a = xlkVar;
    }
}
