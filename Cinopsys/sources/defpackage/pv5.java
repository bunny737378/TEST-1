package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class pv5 extends n2 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, pv5> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected zoi unknownFields;

    public pv5() {
        this.memoizedHashCode = UNINITIALIZED_HASH_CODE;
        this.memoizedSerializedSize = -1;
        this.unknownFields = zoi.f;
    }

    public static pv5 d(Class cls) {
        pv5 pv5Var = defaultInstanceMap.get(cls);
        if (pv5Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                pv5Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (pv5Var != null) {
            return pv5Var;
        }
        try {
            pv5 pv5Var2 = (pv5) ((pv5) dqi.a.allocateInstance(cls)).c(6);
            if (pv5Var2 != null) {
                defaultInstanceMap.put(cls, pv5Var2);
                return pv5Var2;
            }
            w46.q();
            return null;
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public static Object e(Method method, pv5 pv5Var, Object... objArr) {
        try {
            return method.invoke(pv5Var, objArr);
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

    public static final boolean f(pv5 pv5Var, boolean z) {
        byte bByteValue = ((Byte) pv5Var.c(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        ufc ufcVar = ufc.c;
        ufcVar.getClass();
        boolean zC = ufcVar.a(pv5Var.getClass()).c(pv5Var);
        if (z) {
            pv5Var.c(2);
        }
        return zC;
    }

    public static void j(Class cls, pv5 pv5Var) {
        pv5Var.h();
        defaultInstanceMap.put(cls, pv5Var);
    }

    @Override // defpackage.n2
    public final int a(qod qodVar) {
        int iE;
        int iE2;
        if (g()) {
            if (qodVar == null) {
                ufc ufcVar = ufc.c;
                ufcVar.getClass();
                iE2 = ufcVar.a(getClass()).e(this);
            } else {
                iE2 = qodVar.e(this);
            }
            if (iE2 >= 0) {
                return iE2;
            }
            ds.r(bjb.C(iE2, "serialized size must be non-negative, was "));
            return UNINITIALIZED_HASH_CODE;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (qodVar == null) {
            ufc ufcVar2 = ufc.c;
            ufcVar2.getClass();
            iE = ufcVar2.a(getClass()).e(this);
        } else {
            iE = qodVar.e(this);
        }
        k(iE);
        return iE;
    }

    public final jv5 b() {
        return (jv5) c(5);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ufc ufcVar = ufc.c;
        ufcVar.getClass();
        return ufcVar.a(getClass()).j(this, (pv5) obj);
    }

    public final boolean g() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final void h() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final int hashCode() {
        if (g()) {
            ufc ufcVar = ufc.c;
            ufcVar.getClass();
            return ufcVar.a(getClass()).h(this);
        }
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        ufc ufcVar2 = ufc.c;
        ufcVar2.getClass();
        int iH = ufcVar2.a(getClass()).h(this);
        this.memoizedHashCode = iH;
        return iH;
    }

    public final pv5 i() {
        return (pv5) c(4);
    }

    public final void k(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) | (i & Integer.MAX_VALUE);
        } else {
            ds.r(bjb.C(i, "serialized size must be non-negative, was "));
        }
    }

    public final void l(mj2 mj2Var) {
        ufc ufcVar = ufc.c;
        ufcVar.getClass();
        qod qodVarA = ufcVar.a(getClass());
        ztk ztkVar = mj2Var.a;
        if (ztkVar == null) {
            ztkVar = new ztk(mj2Var);
        }
        qodVarA.g(this, ztkVar);
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = zk9.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        zk9.c(this, sb, UNINITIALIZED_HASH_CODE);
        return sb.toString();
    }
}
