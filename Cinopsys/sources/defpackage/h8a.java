package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class h8a extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ l8a y;
    public final /* synthetic */ ArrayList z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h8a(l8a l8aVar, ArrayList arrayList, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = l8aVar;
        this.z = arrayList;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((h8a) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        ArrayList arrayList = this.z;
        l8a l8aVar = this.y;
        switch (b) {
            case 0:
                return new h8a(l8aVar, arrayList, ja3Var, (byte) 0);
            default:
                return new h8a(l8aVar, arrayList, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        c8a c8aVar;
        byte b = this.w;
        woi woiVar = woi.a;
        ArrayList arrayList = this.z;
        l8a l8aVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    uqi uqiVar = l8aVar.b;
                    wv0 wv0Var = l8aVar.g;
                    ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj2 = arrayList.get(i);
                        i++;
                        arrayList2.add(((oqi) obj2).a);
                    }
                    this.x = true;
                    if (uqiVar.b(wv0Var, arrayList2, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                n5g n5gVar = l8aVar.h;
                do {
                    value = n5gVar.getValue();
                    c8aVar = (c8a) value;
                } while (!n5gVar.i(value, c8a.a(c8aVar, null, null, null, null, null, null, c8aVar.g + 1, arrayList.size(), 63)));
                return woiVar;
            default:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    this.x = true;
                    return l8aVar.p(arrayList, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z2) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
