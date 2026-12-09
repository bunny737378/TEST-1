package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class qv5 extends o2 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static final Map<Class<?>, qv5> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected api unknownFields;

    public qv5() {
        this.memoizedHashCode = UNINITIALIZED_HASH_CODE;
        this.memoizedSerializedSize = -1;
        this.unknownFields = api.f;
    }

    public static qv5 k(Class cls) {
        Map<Class<?>, qv5> map = defaultInstanceMap;
        qv5 qv5Var = map.get(cls);
        if (qv5Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                qv5Var = map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (qv5Var != null) {
            return qv5Var;
        }
        try {
            qv5 qv5Var2 = (qv5) ((qv5) eqi.a.allocateInstance(cls)).j(6);
            if (qv5Var2 != null) {
                map.put(cls, qv5Var2);
                return qv5Var2;
            }
            w46.q();
            return null;
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public static Object l(Method method, qv5 qv5Var, Object... objArr) {
        try {
            return method.invoke(qv5Var, objArr);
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

    public static void p(Class cls, qv5 qv5Var) {
        qv5Var.n();
        defaultInstanceMap.put(cls, qv5Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        wfc wfcVar = wfc.b;
        wfcVar.getClass();
        return wfcVar.a(getClass()).g(this, (qv5) obj);
    }

    @Override // defpackage.o2
    public final int g(rod rodVar) {
        int iE;
        int iE2;
        if (m()) {
            if (rodVar == null) {
                wfc wfcVar = wfc.b;
                wfcVar.getClass();
                iE2 = wfcVar.a(getClass()).e(this);
            } else {
                iE2 = rodVar.e(this);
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
        if (rodVar == null) {
            wfc wfcVar2 = wfc.b;
            wfcVar2.getClass();
            iE = wfcVar2.a(getClass()).e(this);
        } else {
            iE = rodVar.e(this);
        }
        q(iE);
        return iE;
    }

    @Override // defpackage.o2
    public final void h(ij2 ij2Var) {
        wfc wfcVar = wfc.b;
        wfcVar.getClass();
        rod rodVarA = wfcVar.a(getClass());
        ehd ehdVar = (ehd) ij2Var.d;
        if (ehdVar == null) {
            ehdVar = new ehd();
            byte[] bArr = l67.a;
            ehdVar.q = ij2Var;
            ij2Var.d = ehdVar;
        }
        rodVarA.f(this, ehdVar);
    }

    public final int hashCode() {
        if (m()) {
            wfc wfcVar = wfc.b;
            wfcVar.getClass();
            return wfcVar.a(getClass()).h(this);
        }
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        wfc wfcVar2 = wfc.b;
        wfcVar2.getClass();
        int iH = wfcVar2.a(getClass()).h(this);
        this.memoizedHashCode = iH;
        return iH;
    }

    public final kv5 i() {
        return (kv5) j(5);
    }

    public abstract Object j(int i);

    public final boolean m() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final void n() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final qv5 o() {
        return (qv5) j(4);
    }

    public final void q(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) | (i & Integer.MAX_VALUE);
        } else {
            ds.r(bjb.C(i, "serialized size must be non-negative, was "));
        }
    }

    public final String toString() {
        return al9.d(this, super.toString());
    }
}
