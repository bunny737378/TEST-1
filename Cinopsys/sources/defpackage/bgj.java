package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class bgj extends ojg implements gt5 {
    public final /* synthetic */ byte w = 1;
    public boolean x;
    public final /* synthetic */ String y;
    public final /* synthetic */ wgj z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bgj(wgj wgjVar, String str, ja3 ja3Var) {
        super(1, ja3Var);
        this.z = wgjVar;
        this.y = str;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((bgj) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        wgj wgjVar = this.z;
        String str = this.y;
        switch (b) {
            case 0:
                return new bgj(wgjVar, str, ja3Var);
            default:
                return new bgj(str, wgjVar, ja3Var);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objQ;
        qh9 qh9VarU;
        String str;
        boolean z;
        gc5 gc5Var;
        byte b = this.w;
        wgj wgjVar = this.z;
        String str2 = this.y;
        jc3 jc3Var = jc3.q;
        gc5 gc5Var2 = null;
        switch (b) {
            case 0:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                b4k b4kVar = wgjVar.e;
                this.x = true;
                Object objF = b4kVar.f(str2, this);
                return objF == jc3Var ? jc3Var : objF;
            default:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    Long lJ0 = edg.J0(str2);
                    if (lJ0 == null) {
                        return null;
                    }
                    f73 f73Var = new f73(wgjVar, lJ0.longValue(), null);
                    this.x = true;
                    objQ = bv3.q(this, f73Var);
                    if (objQ == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objQ = obj;
                }
                ArrayList arrayList = new ArrayList();
                for (zgj zgjVar : (List) objQ) {
                    zgjVar.getClass();
                    List list = zgjVar.n;
                    r2k r2kVar = zgjVar.l;
                    if ((r2kVar == null && (r2kVar = zgjVar.m) == null) || (qh9VarU = bgd.U(r2kVar, "US")) == null) {
                        gc5Var = gc5Var2;
                    } else {
                        boolean z4 = qh9VarU.b == wh9.t;
                        mp4 mp4Var = mp4.q;
                        List list2 = list == null ? mp4Var : list;
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            String str3 = ((chj) it.next()).b;
                            if (str3 != null) {
                                arrayList2.add(str3);
                            }
                        }
                        List listY1 = ql2.y1(ql2.C1(arrayList2));
                        String str4 = qh9VarU.a;
                        String str5 = qh9VarU.c;
                        Integer num = qh9VarU.d;
                        String str6 = qh9VarU.f;
                        String str7 = qh9VarU.g;
                        String str8 = zgjVar.d;
                        if (str8 != null) {
                            str = str8;
                        } else if (list != null) {
                            Iterator it2 = list.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    String str9 = ((chj) it2.next()).d;
                                    if (str9 != null) {
                                        str = str9;
                                    }
                                } else {
                                    str = null;
                                }
                            }
                        } else {
                            str = null;
                        }
                        List list3 = !listY1.isEmpty() ? listY1 : null;
                        if (e77.i(zgjVar.b, "cast")) {
                            z = true;
                        } else {
                            if (list == null) {
                                list = mp4Var;
                            }
                            if (!list.isEmpty()) {
                                Iterator it3 = list.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        if (e77.i(((chj) it3.next()).a, "cast")) {
                                            z = true;
                                        }
                                    }
                                }
                            }
                            z = false;
                        }
                        Integer num2 = zgjVar.j;
                        String str10 = qh9VarU.m;
                        vkj vkjVar = r2kVar.c;
                        gc5Var = new gc5(str4, str5, num, str6, str7, str, list3, num2, (String) null, z4, str10, vkjVar != null ? vkjVar.a : null, qh9VarU.e, (Double) null, qh9VarU.k, qh9VarU.l, qh9VarU.n, (List) null, z, 282624);
                    }
                    if (gc5Var != null) {
                        arrayList.add(gc5Var);
                    }
                    gc5Var2 = null;
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    gc5 gc5Var3 = (gc5) obj2;
                    if (hashSet.add(new k3b(gc5Var3.a, Boolean.valueOf(gc5Var3.j)))) {
                        arrayList3.add(obj2);
                    }
                }
                return new kgb(ayc.k0(arrayList3));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bgj(String str, wgj wgjVar, ja3 ja3Var) {
        super(1, ja3Var);
        this.y = str;
        this.z = wgjVar;
    }
}
