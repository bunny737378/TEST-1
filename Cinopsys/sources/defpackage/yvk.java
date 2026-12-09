package defpackage;

import java.lang.reflect.Field;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public final class yvk extends xuh {
    public static final Unsafe i;
    public static final long j;
    public static final long k;
    public static final long l;
    public static final long m;
    public static final long n;

    static {
        Unsafe unsafeY;
        try {
            try {
                unsafeY = Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                try {
                    unsafeY = (Unsafe) Class.forName("java.security.AccessController").getMethod("doPrivileged", PrivilegedExceptionAction.class).invoke(null, new vpi((byte) 1));
                } catch (Exception unused2) {
                    unsafeY = Y();
                }
            }
            try {
                k = unsafeY.objectFieldOffset(awk.class.getDeclaredField("u"));
                j = unsafeY.objectFieldOffset(awk.class.getDeclaredField("t"));
                l = unsafeY.objectFieldOffset(awk.class.getDeclaredField("q"));
                m = unsafeY.objectFieldOffset(zvk.class.getDeclaredField("a"));
                n = unsafeY.objectFieldOffset(zvk.class.getDeclaredField("b"));
                i = unsafeY;
            } catch (NoSuchFieldException e) {
                w46.n(e);
            }
        } catch (Exception e2) {
            fn2.h("Could not initialize intrinsics", e2);
        }
    }

    public static /* synthetic */ Unsafe Y() throws IllegalAccessException {
        for (Field field : Unsafe.class.getDeclaredFields()) {
            field.setAccessible(true);
            Object obj = field.get(null);
            if (Unsafe.class.isInstance(obj)) {
                return (Unsafe) Unsafe.class.cast(obj);
            }
        }
        throw new NoSuchFieldError("the Unsafe");
    }

    @Override // defpackage.xuh
    public final vvk O(jxk jxkVar) {
        vvk vvkVar;
        vvk vvkVar2 = vvk.d;
        do {
            vvkVar = jxkVar.t;
            if (vvkVar2 == vvkVar) {
                break;
            }
        } while (!U(jxkVar, vvkVar, vvkVar2));
        return vvkVar;
    }

    @Override // defpackage.xuh
    public final zvk Q(jxk jxkVar) {
        zvk zvkVar;
        zvk zvkVar2 = zvk.c;
        do {
            zvkVar = jxkVar.u;
            if (zvkVar2 == zvkVar) {
                break;
            }
        } while (!W(jxkVar, zvkVar, zvkVar2));
        return zvkVar;
    }

    @Override // defpackage.xuh
    public final void S(zvk zvkVar, zvk zvkVar2) {
        i.putObject(zvkVar, n, zvkVar2);
    }

    @Override // defpackage.xuh
    public final void T(zvk zvkVar, Thread thread) {
        i.putObject(zvkVar, m, thread);
    }

    @Override // defpackage.xuh
    public final boolean U(jxk jxkVar, vvk vvkVar, vvk vvkVar2) {
        return qqh.B(i, jxkVar, j, vvkVar, vvkVar2);
    }

    @Override // defpackage.xuh
    public final boolean V(awk awkVar, Object obj, Object obj2) {
        return qqh.B(i, awkVar, l, obj, obj2);
    }

    @Override // defpackage.xuh
    public final boolean W(awk awkVar, zvk zvkVar, zvk zvkVar2) {
        return qqh.B(i, awkVar, k, zvkVar, zvkVar2);
    }
}
