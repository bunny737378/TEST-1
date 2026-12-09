package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class r1d {
    public static final s1d a;

    static {
        s1d s1dVar = null;
        try {
            s1dVar = (s1d) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (s1dVar == null) {
            s1dVar = new s1d();
        }
        a = s1dVar;
    }

    public static kg2 a(Class cls) {
        a.getClass();
        return new kg2(cls);
    }

    public static void b(dki dkiVar, eki ekiVar) {
        s1d s1dVar = a;
        List listSingletonList = Collections.singletonList(ekiVar);
        s1dVar.getClass();
        listSingletonList.getClass();
        if (dkiVar.v == null) {
            dkiVar.v = listSingletonList;
        } else {
            w46.i(dkiVar, "' have already been initialized.", "Upper bounds of type parameter '");
        }
    }

    public static eki c(Class cls) {
        kg2 kg2VarA = a(cls);
        List list = Collections.EMPTY_LIST;
        a.getClass();
        list.getClass();
        return new eki(kg2VarA, list, 0);
    }

    public static eki d(Class cls, kd7 kd7Var) {
        kg2 kg2VarA = a(cls);
        List listSingletonList = Collections.singletonList(kd7Var);
        a.getClass();
        listSingletonList.getClass();
        return new eki(kg2VarA, listSingletonList, 0);
    }

    public static eki e(Class cls, kd7... kd7VarArr) {
        kg2 kg2VarA = a(cls);
        List listE1 = ze0.e1(kd7VarArr);
        a.getClass();
        return new eki(kg2VarA, listE1, 0);
    }
}
