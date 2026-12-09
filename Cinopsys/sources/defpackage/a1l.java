package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class a1l extends dzk {
    private static final Map zzb = new ConcurrentHashMap();
    protected t4l zzc;
    private int zzd;

    public a1l() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = t4l.f;
    }

    public static void f(Class cls, a1l a1lVar) {
        a1lVar.e();
        zzb.put(cls, a1lVar);
    }

    public static final boolean i(a1l a1lVar, boolean z) {
        byte bByteValue = ((Byte) a1lVar.j(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zC = p3l.b.a(a1lVar.getClass()).c(a1lVar);
        if (z) {
            a1lVar.j(2);
        }
        return zC;
    }

    public static a1l m(Class cls) {
        Map map = zzb;
        a1l a1lVar = (a1l) map.get(cls);
        if (a1lVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                a1lVar = (a1l) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (a1lVar != null) {
            return a1lVar;
        }
        try {
            a1l a1lVar2 = (a1l) ((a1l) a5l.a.allocateInstance(cls)).j(6);
            if (a1lVar2 != null) {
                map.put(cls, a1lVar2);
                return a1lVar2;
            }
            w46.q();
            return null;
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public static a1l o(a1l a1lVar, byte[] bArr) throws c2l {
        int length = bArr.length;
        j0l j0lVar = j0l.a;
        int i = gzk.a;
        j0l j0lVar2 = j0l.a;
        if (length != 0) {
            a1l a1lVarN = a1lVar.n();
            try {
                x3l x3lVarA = p3l.b.a(a1lVarN.getClass());
                x3lVarA.e(a1lVarN, bArr, 0, length, new ie0(j0lVar2));
                x3lVarA.a(a1lVarN);
                a1lVar = a1lVarN;
            } catch (c2l e) {
                throw e;
            } catch (IOException e2) {
                if (e2.getCause() instanceof c2l) {
                    throw ((c2l) e2.getCause());
                }
                throw new c2l(e2.getMessage(), e2);
            } catch (IndexOutOfBoundsException unused) {
                vm4.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            } catch (r4l e3) {
                vm4.l(e3.getMessage());
                return null;
            }
        }
        if (a1lVar == null || i(a1lVar, true)) {
            return a1lVar;
        }
        vm4.l(new r4l().getMessage());
        return null;
    }

    public static Object p(Method method, a1l a1lVar, Object... objArr) {
        try {
            return method.invoke(a1lVar, objArr);
        } catch (IllegalAccessException e) {
            fn2.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            fn2.h("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    @Override // defpackage.dzk
    public final void a(ij2 ij2Var) {
        x3l x3lVarA = p3l.b.a(getClass());
        b0l b0lVar = (b0l) ij2Var.d;
        if (b0lVar == null) {
            b0lVar = new b0l(ij2Var);
        }
        x3lVarA.h(this, b0lVar);
    }

    @Override // defpackage.dzk
    public final int c(x3l x3lVar) {
        if (h()) {
            int i = x3lVar.i(this);
            if (i >= 0) {
                return i;
            }
            ds.r(bjb.C(i, "serialized size must be non-negative, was "));
            return 0;
        }
        int i2 = this.zzd & Integer.MAX_VALUE;
        if (i2 != Integer.MAX_VALUE) {
            return i2;
        }
        int i3 = x3lVar.i(this);
        if (i3 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | i3;
            return i3;
        }
        ds.r(bjb.C(i3, "serialized size must be non-negative, was "));
        return 0;
    }

    @Override // defpackage.dzk
    public final int d() {
        if (h()) {
            int i = p3l.b.a(getClass()).i(this);
            if (i >= 0) {
                return i;
            }
            ds.r(bjb.C(i, "serialized size must be non-negative, was "));
            return 0;
        }
        int i2 = this.zzd & Integer.MAX_VALUE;
        if (i2 != Integer.MAX_VALUE) {
            return i2;
        }
        int i3 = p3l.b.a(getClass()).i(this);
        if (i3 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | i3;
            return i3;
        }
        ds.r(bjb.C(i3, "serialized size must be non-negative, was "));
        return 0;
    }

    public final void e() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return p3l.b.a(getClass()).d(this, (a1l) obj);
    }

    public final void g() {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final boolean h() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public final int hashCode() {
        if (h()) {
            return p3l.b.a(getClass()).g(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iG = p3l.b.a(getClass()).g(this);
        this.zza = iG;
        return iG;
    }

    public abstract Object j(int i);

    public final u0l k() {
        return (u0l) j(5);
    }

    public final u0l l() {
        u0l u0lVar = (u0l) j(5);
        a1l a1lVar = u0lVar.q;
        if (!a1lVar.getClass().isInstance(this)) {
            ds.i("mergeFrom(MessageLite) can only merge messages of the same type.");
            return null;
        }
        if (!a1lVar.equals(this)) {
            if (!u0lVar.t.h()) {
                u0lVar.c();
            }
            a1l a1lVar2 = u0lVar.t;
            p3l.b.a(a1lVar2.getClass()).f(a1lVar2, this);
        }
        return u0lVar;
    }

    public final a1l n() {
        return (a1l) j(4);
    }

    public final String toString() {
        return j3l.a(this, super.toString());
    }
}
