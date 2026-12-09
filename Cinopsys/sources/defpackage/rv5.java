package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class rv5 extends p2 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static final Map<Class<?>, rv5> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected bpi unknownFields;

    public rv5() {
        this.memoizedHashCode = UNINITIALIZED_HASH_CODE;
        this.memoizedSerializedSize = -1;
        this.unknownFields = bpi.f;
    }

    public static rv5 c(Class cls) {
        Map<Class<?>, rv5> map = defaultInstanceMap;
        rv5 rv5Var = map.get(cls);
        if (rv5Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                rv5Var = map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (rv5Var != null) {
            return rv5Var;
        }
        try {
            rv5 rv5Var2 = (rv5) ((rv5) fqi.a.allocateInstance(cls)).b(6);
            if (rv5Var2 != null) {
                map.put(cls, rv5Var2);
                return rv5Var2;
            }
            w46.q();
            return null;
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public static Object d(Method method, rv5 rv5Var, Object... objArr) {
        try {
            return method.invoke(rv5Var, objArr);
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

    public static final boolean e(rv5 rv5Var, boolean z) {
        byte bByteValue = ((Byte) rv5Var.b(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        xfc xfcVar = xfc.b;
        xfcVar.getClass();
        boolean zC = xfcVar.a(rv5Var.getClass()).c(rv5Var);
        if (z) {
            rv5Var.b(2);
        }
        return zC;
    }

    public static void i(Class cls, rv5 rv5Var) {
        rv5Var.g();
        defaultInstanceMap.put(cls, rv5Var);
    }

    @Override // defpackage.p2
    public final int a(sod sodVar) {
        int iH;
        int iH2;
        if (f()) {
            if (sodVar == null) {
                xfc xfcVar = xfc.b;
                xfcVar.getClass();
                iH2 = xfcVar.a(getClass()).h(this);
            } else {
                iH2 = sodVar.h(this);
            }
            if (iH2 >= 0) {
                return iH2;
            }
            ds.r(bjb.C(iH2, "serialized size must be non-negative, was "));
            return UNINITIALIZED_HASH_CODE;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (sodVar == null) {
            xfc xfcVar2 = xfc.b;
            xfcVar2.getClass();
            iH = xfcVar2.a(getClass()).h(this);
        } else {
            iH = sodVar.h(this);
        }
        j(iH);
        return iH;
    }

    public abstract Object b(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        xfc xfcVar = xfc.b;
        xfcVar.getClass();
        return xfcVar.a(getClass()).e(this, (rv5) obj);
    }

    public final boolean f() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final void g() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final rv5 h() {
        return (rv5) b(4);
    }

    public final int hashCode() {
        if (f()) {
            xfc xfcVar = xfc.b;
            xfcVar.getClass();
            return xfcVar.a(getClass()).g(this);
        }
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        xfc xfcVar2 = xfc.b;
        xfcVar2.getClass();
        int iG = xfcVar2.a(getClass()).g(this);
        this.memoizedHashCode = iG;
        return iG;
    }

    public final void j(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) | (i & Integer.MAX_VALUE);
        } else {
            ds.r(bjb.C(i, "serialized size must be non-negative, was "));
        }
    }

    public final void k(bz bzVar) {
        xfc xfcVar = xfc.b;
        xfcVar.getClass();
        sod sodVarA = xfcVar.a(getClass());
        p26 p26Var = (p26) bzVar.c;
        if (p26Var == null) {
            p26Var = new p26(bzVar);
        }
        sodVarA.i(this, p26Var);
    }

    public final String toString() {
        return bl9.d(this, super.toString());
    }
}
