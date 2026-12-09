package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class j6h {
    public final zmh a;
    public final ef8 b;
    public final LinkedHashMap c;

    public j6h(zmh zmhVar) {
        zmhVar.getClass();
        this.a = zmhVar;
        this.b = new ef8("TextlessBackdrops");
        this.c = new LinkedHashMap();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(int i, boolean z, ja3 ja3Var) {
        i6h i6hVar;
        String str;
        if (ja3Var instanceof i6h) {
            i6hVar = (i6h) ja3Var;
            int i2 = i6hVar.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                i6hVar.y = i2 - Integer.MIN_VALUE;
            } else {
                i6hVar = new i6h(this, ja3Var);
            }
        } else {
            i6hVar = new i6h(this, ja3Var);
        }
        Object objW = i6hVar.w;
        int i3 = i6hVar.y;
        LinkedHashMap linkedHashMap = this.c;
        if (i3 == 0) {
            d26.N(objW);
            String str2 = (z ? "movie" : "show") + ":" + i;
            if (linkedHashMap.containsKey(str2)) {
                return linkedHashMap.get(str2);
            }
            azd azdVar = new azd(z, this, i, str2, null);
            i6hVar.v = str2;
            i6hVar.y = 1;
            objW = bv3.W(4000L, azdVar, i6hVar);
            jc3 jc3Var = jc3.q;
            if (objW == jc3Var) {
                return jc3Var;
            }
            str = str2;
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = i6hVar.v;
            d26.N(objW);
        }
        dcd dcdVar = (dcd) objW;
        if (dcdVar != null) {
            Object obj = dcdVar.q;
            if (!(obj instanceof acd)) {
                linkedHashMap.put(str, (String) obj);
                return obj;
            }
        }
        return null;
    }
}
