package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ai6 extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ ki6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ai6(ki6 ki6Var, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = ki6Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((ai6) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        ki6 ki6Var = this.y;
        switch (b) {
            case 0:
                return new ai6(ki6Var, ja3Var, (byte) 0);
            case 1:
                return new ai6(ki6Var, ja3Var, (byte) 1);
            default:
                return new ai6(ki6Var, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        ki6 ki6Var = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                x9i x9iVar = ki6Var.a;
                this.x = true;
                obj = x9iVar.d("movies", this);
                if (obj == jc3Var) {
                    return jc3Var;
                }
                pbd pbdVar = (pbd) obj;
                if (pbdVar.a()) {
                    List<oyh> list = (List) pbdVar.d;
                    if (list != null) {
                        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
                        for (oyh oyhVar : list) {
                            arrayList.add(new ha4(oyhVar.b, oyhVar.a));
                        }
                        return arrayList;
                    }
                    ds.r("Response body is null");
                } else {
                    w46.g(pbdVar);
                }
                return null;
            case 1:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                x9i x9iVar2 = ki6Var.a;
                this.x = true;
                bm2 bm2Var = x9iVar2.a;
                obj = bm2Var.e(qo6.b, "networks", tw.v, new s9i(bm2Var, (byte) 27), this);
                if (obj == jc3Var) {
                    return jc3Var;
                }
                pbd pbdVar2 = (pbd) obj;
                if (pbdVar2.a()) {
                    List<j2i> list2 = (List) pbdVar2.d;
                    if (list2 != null) {
                        ArrayList arrayList2 = new ArrayList(rl2.t0(list2, 10));
                        for (j2i j2iVar : list2) {
                            arrayList2.add(new oa4(j2iVar.c.a, j2iVar.a, j2iVar.b));
                        }
                        return arrayList2;
                    }
                    ds.r("Response body is null");
                } else {
                    w46.g(pbdVar2);
                }
                return null;
            default:
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                x9i x9iVar3 = ki6Var.a;
                this.x = true;
                obj = x9iVar3.d("shows", this);
                if (obj == jc3Var) {
                    return jc3Var;
                }
                pbd pbdVar3 = (pbd) obj;
                if (pbdVar3.a()) {
                    List<oyh> list3 = (List) pbdVar3.d;
                    if (list3 != null) {
                        ArrayList arrayList3 = new ArrayList(rl2.t0(list3, 10));
                        for (oyh oyhVar2 : list3) {
                            arrayList3.add(new ha4(oyhVar2.b, oyhVar2.a));
                        }
                        return arrayList3;
                    }
                    ds.r("Response body is null");
                } else {
                    w46.g(pbdVar3);
                }
                return null;
        }
    }
}
