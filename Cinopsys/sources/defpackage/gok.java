package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class gok extends ink {
    private static final ConcurrentMap zzd = new ConcurrentHashMap();
    private int zzb;
    protected rpk zzc;

    public gok() {
        this.zza = 0;
        this.zzb = -1;
        this.zzc = rpk.f;
    }

    public static gok d(gok gokVar, gj2 gj2Var, aok aokVar) throws vok {
        gok gokVarI = gokVar.i();
        try {
            mpk mpkVarA = jpk.b.a(gokVarI.getClass());
            hj2 hj2Var = (hj2) gj2Var.c;
            if (hj2Var == null) {
                hj2Var = new hj2(gj2Var, false);
            }
            mpkVarA.k(gokVarI, hj2Var, aokVar);
            mpkVarA.c(gokVarI);
            return gokVarI;
        } catch (IOException e) {
            if (e.getCause() instanceof vok) {
                throw ((vok) e.getCause());
            }
            throw new vok(e.getMessage(), e);
        } catch (qpk e2) {
            vbd.v(e2.getMessage());
            return null;
        } catch (RuntimeException e3) {
            if (e3.getCause() instanceof vok) {
                throw ((vok) e3.getCause());
            }
            throw e3;
        } catch (vok e4) {
            if (e4.q) {
                throw new vok(e4.getMessage(), e4);
            }
            throw e4;
        }
    }

    public static gok e(gok gokVar, byte[] bArr, aok aokVar) throws vok {
        int length = bArr.length;
        if (length != 0) {
            gok gokVarI = gokVar.i();
            try {
                mpk mpkVarA = jpk.b.a(gokVarI.getClass());
                mpkVarA.h(gokVarI, bArr, 0, length, new ie0(aokVar));
                mpkVarA.c(gokVarI);
                gokVar = gokVarI;
            } catch (IndexOutOfBoundsException unused) {
                vbd.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            } catch (qpk e) {
                vbd.v(e.getMessage());
                return null;
            } catch (vok e2) {
                if (e2.q) {
                    throw new vok(e2.getMessage(), e2);
                }
                throw e2;
            } catch (IOException e3) {
                if (e3.getCause() instanceof vok) {
                    throw ((vok) e3.getCause());
                }
                throw new vok(e3.getMessage(), e3);
            }
        }
        r(gokVar);
        return gokVar;
    }

    public static fok m(Class cls) {
        ConcurrentMap concurrentMap = zzd;
        Object obj = concurrentMap.get(cls);
        if (obj == null) {
            n(cls);
            obj = concurrentMap.get(cls);
        }
        if (obj == null) {
            ds.r("Default instance cannot be null.");
            return null;
        }
        if (obj instanceof fok) {
            return (fok) obj;
        }
        fok fokVar = new fok((gok) obj);
        return concurrentMap.replace(cls, obj, fokVar) ? fokVar : (fok) concurrentMap.get(cls);
    }

    public static gok n(Class cls) {
        ConcurrentMap concurrentMap = zzd;
        Object obj = concurrentMap.get(cls);
        if (obj == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                obj = concurrentMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (obj == null) {
            try {
                obj = (gok) ((gok) vpk.a.allocateInstance(cls)).s(6);
                if (obj == null) {
                    w46.q();
                    return null;
                }
                concurrentMap.put(cls, obj);
            } catch (InstantiationException e2) {
                throw new IllegalStateException(e2);
            }
        }
        return obj instanceof gok ? (gok) obj : ((fok) obj).a();
    }

    public static void o(Class cls, gok gokVar) {
        gokVar.h();
        zzd.put(cls, gokVar);
    }

    public static Object p(Method method, gok gokVar, Object... objArr) {
        try {
            return method.invoke(gokVar, objArr);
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

    public static final boolean q(gok gokVar, boolean z) {
        Object objS = gokVar.s(1);
        if (objS != null) {
            if (objS instanceof Byte) {
                byte bByteValue = ((Byte) objS).byteValue();
                if (bByteValue != 1) {
                    if (bByteValue == 0) {
                        return false;
                    }
                }
            }
            boolean zF = jpk.b.a(gokVar.getClass()).f(gokVar);
            if (z) {
                gokVar.s(2);
            }
            return zF;
        }
        return true;
    }

    public static void r(gok gokVar) throws vok {
        if (gokVar == null || q(gokVar, true)) {
            return;
        }
        vbd.v(new qpk().getMessage());
    }

    @Override // defpackage.ink
    public final int c(mpk mpkVar) {
        int iJ;
        int iJ2;
        if (g()) {
            if (mpkVar == null) {
                iJ2 = jpk.b.a(getClass()).j(this);
            } else {
                iJ2 = mpkVar.j(this);
            }
            if (iJ2 >= 0) {
                return iJ2;
            }
            ds.r(bjb.s(new StringBuilder(String.valueOf(iJ2).length() + 42), "serialized size must be non-negative, was ", iJ2));
            return 0;
        }
        int i = this.zzb & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        if (mpkVar == null) {
            iJ = jpk.b.a(getClass()).j(this);
        } else {
            iJ = mpkVar.j(this);
        }
        l(iJ);
        return iJ;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return jpk.b.a(getClass()).g(this, (gok) obj);
    }

    public final void f(znk znkVar) {
        mpk mpkVarA = jpk.b.a(getClass());
        ehd ehdVar = (ehd) znkVar.q;
        if (ehdVar == null) {
            ehdVar = new ehd();
            ehdVar.q = znkVar;
            znkVar.q = ehdVar;
        }
        mpkVarA.i(this, ehdVar);
    }

    public final boolean g() {
        return this.zzb < 0;
    }

    public final void h() {
        this.zzb &= Integer.MAX_VALUE;
    }

    public final int hashCode() {
        if (g()) {
            return jpk.b.a(getClass()).d(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iD = jpk.b.a(getClass()).d(this);
        this.zza = iD;
        return iD;
    }

    public final gok i() {
        return (gok) s(4);
    }

    public final eok j() {
        return (eok) s(5);
    }

    public final eok k() {
        eok eokVar = (eok) s(5);
        eokVar.f(this);
        return eokVar;
    }

    public final void l(int i) {
        if (i >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | i;
        } else {
            ds.r(bjb.s(new StringBuilder(String.valueOf(i).length() + 42), "serialized size must be non-negative, was ", i));
        }
    }

    public abstract Object s(int i);

    public final String toString() {
        return fpk.a(this, super.toString());
    }
}
