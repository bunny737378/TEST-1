package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class kg2 implements hg2, if7, yc7 {
    public static final Map t;
    public final Class q;

    static {
        List listO = bn1.O(et5.class, gt5.class, ut5.class, vt5.class, wt5.class, xt5.class, yt5.class, zt5.class, au5.class, bu5.class, ft5.class, ht5.class, it5.class, jt5.class, kt5.class, lt5.class, mt5.class, nt5.class, ot5.class, pt5.class, rt5.class, st5.class, tt5.class);
        ArrayList arrayList = new ArrayList(rl2.t0(listO, 10));
        int i = 0;
        for (Object obj : listO) {
            int i2 = i + 1;
            if (i < 0) {
                bn1.b0();
                throw null;
            }
            arrayList.add(new k3b((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        t = jk8.b0(arrayList);
    }

    public kg2(Class cls) {
        cls.getClass();
        this.q = cls;
    }

    @Override // defpackage.if7
    public final GenericDeclaration a() {
        return this.q;
    }

    @Override // defpackage.hg2
    public final Class b() {
        return this.q;
    }

    public final String c() {
        String strI;
        Class cls = this.q;
        cls.getClass();
        String strConcat = null;
        if (cls.isAnonymousClass() || cls.isLocalClass()) {
            return null;
        }
        if (!cls.isArray()) {
            String strI2 = e9e.i(cls.getName());
            return strI2 == null ? cls.getCanonicalName() : strI2;
        }
        Class<?> componentType = cls.getComponentType();
        if (componentType.isPrimitive() && (strI = e9e.i(componentType.getName())) != null) {
            strConcat = strI.concat("Array");
        }
        return strConcat == null ? "kotlin.Array" : strConcat;
    }

    public final String d() {
        String strG;
        Class cls = this.q;
        cls.getClass();
        String strConcat = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            if (!cls.isArray()) {
                String strG2 = e9e.G(cls.getName());
                return strG2 == null ? cls.getSimpleName() : strG2;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (strG = e9e.G(componentType.getName())) != null) {
                strConcat = strG.concat("Array");
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return xcg.r1(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            return xcg.q1('$', simpleName, simpleName);
        }
        return xcg.r1(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    public final boolean e(Object obj) {
        Class clsH = this.q;
        clsH.getClass();
        Map map = t;
        map.getClass();
        Integer num = (Integer) map.get(clsH);
        if (num != null) {
            return bki.K(num.intValue(), obj);
        }
        if (clsH.isPrimitive()) {
            clsH = ual.H(r1d.a(clsH));
        }
        return clsH.isInstance(obj);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof kg2) && ual.H(this).equals(ual.H((kg2) obj));
    }

    public final int hashCode() {
        return ual.H(this).hashCode();
    }

    public final String toString() {
        return this.q.toString() + " (Kotlin reflection is not available)";
    }
}
