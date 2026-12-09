package defpackage;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class jg2 {
    public static final ConcurrentHashMap d = new ConcurrentHashMap();
    public static final ConcurrentHashMap e = new ConcurrentHashMap();
    public final boolean a;
    public final IdentityHashMap b = new IdentityHashMap();
    public final List c;

    public jg2(Class cls, boolean z) {
        this.a = z;
        qgl.p("cannot ignore case on an enum: " + cls, (z && cls.isEnum()) ? false : true);
        TreeSet treeSet = new TreeSet(new pk5((byte) 15));
        for (Field field : cls.getDeclaredFields()) {
            pa5 pa5VarC = pa5.c(field);
            if (pa5VarC != null) {
                String strIntern = pa5VarC.d;
                strIntern = z ? strIntern.toLowerCase(Locale.US).intern() : strIntern;
                pa5 pa5Var = (pa5) this.b.get(strIntern);
                qgl.r(pa5Var == null, "two fields have the same %sname <%s>: %s and %s", z ? "case-insensitive " : "", strIntern, field, pa5Var == null ? null : pa5Var.b);
                this.b.put(strIntern, pa5VarC);
                treeSet.add(strIntern);
            }
        }
        Class superclass = cls.getSuperclass();
        if (superclass != null) {
            jg2 jg2VarB = b(superclass, z);
            treeSet.addAll(jg2VarB.c);
            for (Map.Entry entry : jg2VarB.b.entrySet()) {
                String str = (String) entry.getKey();
                if (!this.b.containsKey(str)) {
                    this.b.put(str, entry.getValue());
                }
            }
        }
        this.c = treeSet.isEmpty() ? Collections.EMPTY_LIST : Collections.unmodifiableList(new ArrayList(treeSet));
    }

    public static jg2 b(Class cls, boolean z) {
        if (cls == null) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = z ? e : d;
        jg2 jg2Var = (jg2) concurrentHashMap.get(cls);
        if (jg2Var != null) {
            return jg2Var;
        }
        jg2 jg2Var2 = new jg2(cls, z);
        jg2 jg2Var3 = (jg2) concurrentHashMap.putIfAbsent(cls, jg2Var2);
        return jg2Var3 == null ? jg2Var2 : jg2Var3;
    }

    public final pa5 a(String str) {
        if (str != null) {
            if (this.a) {
                str = str.toLowerCase(Locale.US);
            }
            str = str.intern();
        }
        return (pa5) this.b.get(str);
    }
}
