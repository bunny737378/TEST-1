package defpackage;

import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class us4 implements id7 {
    public final /* synthetic */ byte a = 0;
    public final crb b;
    public final Object c;
    public final Serializable d;

    public us4(rag ragVar, gt5 gt5Var) {
        ragVar.getClass();
        this.c = ragVar;
        List listO = bn1.O(rag.t, rag.u, rag.v, rag.w, rag.x);
        int iQ = kk8.Q(rl2.t0(listO, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ < 16 ? 16 : iQ);
        for (Object obj : listO) {
            linkedHashMap.put(gt5Var.j(obj), obj);
        }
        this.d = linkedHashMap;
        this.b = zsk.e("StoreReplacementMode", zqb.M);
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        byte b = this.a;
        Object obj = this.c;
        Serializable serializable = this.d;
        switch (b) {
            case 0:
                Enum r3 = (Enum) ((Map) obj).get(jv3Var.u());
                return r3 == null ? (Enum) serializable : r3;
            default:
                rag ragVar = (rag) ((LinkedHashMap) serializable).get(jv3Var.u());
                return ragVar == null ? (rag) obj : ragVar;
        }
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        switch (this.a) {
            case 0:
                ((Enum) obj).getClass();
                throw new zca("Serialization is not implemented because it is not needed.");
            default:
                ((rag) obj).getClass();
                throw new zca("Serialization is not implemented because it is not needed.");
        }
    }

    @Override // defpackage.id7
    public final i9e e() {
        byte b = this.a;
        return this.b;
    }

    public us4(String str, Map map, Enum r4) {
        r4.getClass();
        this.c = map;
        this.d = r4;
        this.b = zsk.e(str, zqb.M);
    }

    public us4(String str, Enum r8, gt5 gt5Var) {
        r8.getClass();
        Object[] enumConstants = r8.getClass().getEnumConstants();
        enumConstants.getClass();
        int iQ = kk8.Q(enumConstants.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ < 16 ? 16 : iQ);
        for (Object obj : enumConstants) {
            linkedHashMap.put(gt5Var.j(obj), obj);
        }
        this(str, linkedHashMap, r8);
    }
}
