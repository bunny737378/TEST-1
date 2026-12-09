package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class ufc {
    public static final ufc c = new ufc();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final vjk a = new vjk((byte) 1);

    public final qod a(Class cls) {
        j25 j25Var;
        qod qodVarZ;
        Class cls2;
        k67.a("messageType", cls);
        ConcurrentHashMap concurrentHashMap = this.b;
        qod qodVar = (qod) concurrentHashMap.get(cls);
        if (qodVar != null) {
            return qodVar;
        }
        Class cls3 = yod.a;
        if (!pv5.class.isAssignableFrom(cls) && (cls2 = yod.a) != null && !cls2.isAssignableFrom(cls)) {
            ds.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        uxc uxcVarA = ((vi8) this.a.q).a(cls);
        if ((uxcVarA.d & 2) == 2) {
            if (pv5.class.isAssignableFrom(cls)) {
                qodVarZ = new fl9(yod.c, k25.a, uxcVarA.a);
            } else {
                cpi cpiVar = yod.b;
                j25 j25Var2 = k25.b;
                if (j25Var2 == null) {
                    ds.r("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                qodVarZ = new fl9(cpiVar, j25Var2, uxcVarA.a);
            }
        } else if (pv5.class.isAssignableFrom(cls)) {
            qodVarZ = cl9.z(uxcVarA, iba.b, s38.b, yod.c, lra.E(uxcVarA.a()) != 1 ? k25.a : null, mj8.b);
        } else {
            hba hbaVar = iba.a;
            r38 r38Var = s38.a;
            cpi cpiVar2 = yod.b;
            if (lra.E(uxcVarA.a()) != 1) {
                j25 j25Var3 = k25.b;
                if (j25Var3 == null) {
                    ds.r("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                j25Var = j25Var3;
            } else {
                j25Var = null;
            }
            qodVarZ = cl9.z(uxcVarA, hbaVar, r38Var, cpiVar2, j25Var, mj8.a);
        }
        qod qodVar2 = (qod) concurrentHashMap.putIfAbsent(cls, qodVarZ);
        return qodVar2 != null ? qodVar2 : qodVarZ;
    }
}
