package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class n5j extends ojg implements vt5 {
    public final /* synthetic */ List A;
    public final /* synthetic */ w6j B;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ sg5 y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n5j(ja3 ja3Var, List list, w6j w6jVar, byte b) {
        super(3, ja3Var);
        this.w = b;
        this.A = list;
        this.B = w6jVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        w6j w6jVar = this.B;
        List list = this.A;
        sg5 sg5Var = (sg5) obj;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                n5j n5jVar = new n5j(ja3Var, list, w6jVar, (byte) 0);
                n5jVar.y = sg5Var;
                n5jVar.z = obj2;
                return n5jVar.x(woiVar);
            case 1:
                n5j n5jVar2 = new n5j(ja3Var, list, w6jVar, (byte) 1);
                n5jVar2.y = sg5Var;
                n5jVar2.z = obj2;
                return n5jVar2.x(woiVar);
            case 2:
                n5j n5jVar3 = new n5j(ja3Var, list, w6jVar, (byte) 2);
                n5jVar3.y = sg5Var;
                n5jVar3.z = obj2;
                return n5jVar3.x(woiVar);
            default:
                n5j n5jVar4 = new n5j(ja3Var, list, w6jVar, (byte) 3);
                n5jVar4.y = sg5Var;
                n5jVar4.z = obj2;
                return n5jVar4.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        rg5 g87Var;
        rg5 g87Var2;
        sg5 sg5Var;
        rg5 g87Var3;
        byte b = this.w;
        tp4 tp4Var = tp4.q;
        woi woiVar = woi.a;
        w6j w6jVar = this.B;
        List list = this.A;
        jc3 jc3Var = jc3.q;
        byte b2 = 1;
        switch (b) {
            case 0:
                sg5 sg5Var2 = this.y;
                Object obj2 = this.z;
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                f42 f42VarB = di5.b(v8h.a(), new n5j(null, list, w6jVar, b2));
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var2, f42VarB, this) == jc3Var ? jc3Var : woiVar;
            case 1:
                sg5 sg5Var3 = this.y;
                Object obj3 = this.z;
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ArrayList arrayListD0 = ql2.D0(ql2.y1(ql2.C1(list)), 900);
                if (arrayListD0.isEmpty()) {
                    g87Var = new ba0(mp4.q, (byte) 7);
                } else {
                    gu3 gu3Var = gu3.a;
                    String strB = gu3.B();
                    ArrayList arrayList = new ArrayList(rl2.t0(arrayListD0, 10));
                    int size = arrayListD0.size();
                    int i = 0;
                    while (i < size) {
                        Object obj4 = arrayListD0.get(i);
                        i++;
                        List list2 = (List) obj4;
                        wu4 wu4Var = w6jVar.e;
                        wu4Var.getClass();
                        list2.getClass();
                        StringBuilder sb = new StringBuilder();
                        sb.append("\n        SELECT e.show_backend_id, e.season_number,\n               COALESCE(s.aired_episodes, 0) as total_count,\n               SUM(CASE WHEN e.is_watched = 1 AND e.first_aired IS NOT NULL AND e.first_aired <= ? THEN 1 ELSE 0 END) as watched_count\n        FROM episodes e\n        LEFT JOIN seasons s ON e.show_backend_id = s.show_backend_id AND e.season_number = s.season_number\n        WHERE e.show_backend_id IN (");
                        qgl.h(list2.size(), sb);
                        sb.append(")");
                        sb.append("\n");
                        sb.append("        GROUP BY e.show_backend_id, e.season_number");
                        arrayList.add(jn4.D(wu4Var.a, new String[]{"episodes", "seasons"}, new cu4(tb2.q(sb, "\n", "    "), strB, list2, null, (byte) 3)));
                    }
                    g87Var = new g87((rg5[]) ql2.y1(arrayList).toArray(new rg5[0]), (byte) 5);
                }
                this.y = r21;
                this.z = 0;
                this.x = true;
                return ual.y(sg5Var3, g87Var, this) == jc3Var ? jc3Var : woiVar;
            case 2:
                sg5 sg5Var4 = this.y;
                Object obj5 = this.z;
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ArrayList arrayListD1 = ql2.D0(ql2.y1(ql2.C1(list)), 900);
                if (arrayListD1.isEmpty()) {
                    g87Var2 = new ba0(tp4Var, (byte) 7);
                } else {
                    ArrayList arrayList2 = new ArrayList(rl2.t0(arrayListD1, 10));
                    int i2 = 0;
                    for (int size2 = arrayListD1.size(); i2 < size2; size2 = size2) {
                        Object obj6 = arrayListD1.get(i2);
                        i2++;
                        List list3 = (List) obj6;
                        wu4 wu4Var2 = w6jVar.e;
                        wu4Var2.getClass();
                        list3.getClass();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("SELECT show_backend_id, season_number, episode_number, watched_at FROM episodes WHERE is_watched = 1 AND show_backend_id IN (");
                        arrayList2.add(jn4.D(wu4Var2.a, new String[]{"episodes"}, new nw1(lra.q(")", sb2, list3), list3, null, (byte) 8)));
                        arrayListD1 = arrayListD1;
                    }
                    g87Var2 = new g87((rg5[]) ql2.y1(arrayList2).toArray(new rg5[0]), (byte) 6);
                }
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var4, g87Var2, this) == jc3Var ? jc3Var : woiVar;
            default:
                sg5 sg5Var5 = this.y;
                Object obj7 = this.z;
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ArrayList arrayListD2 = ql2.D0(ql2.y1(ql2.C1(list)), 900);
                if (arrayListD2.isEmpty()) {
                    g87Var3 = new ba0(tp4Var, (byte) 7);
                    sg5Var = null;
                } else {
                    ArrayList arrayList3 = new ArrayList(rl2.t0(arrayListD2, 10));
                    int i3 = 0;
                    for (int size3 = arrayListD2.size(); i3 < size3; size3 = size3) {
                        Object obj8 = arrayListD2.get(i3);
                        i3++;
                        List list4 = (List) obj8;
                        rud rudVar = w6jVar.d;
                        rudVar.getClass();
                        list4.getClass();
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("SELECT show_backend_id, season_number FROM seasons WHERE is_in_watchlist = 1 AND show_backend_id IN (");
                        arrayList3.add(jn4.D(rudVar.a, new String[]{"seasons"}, new mud(lra.q(")", sb3, list4), list4, null, (byte) 2)));
                        arrayListD2 = arrayListD2;
                    }
                    sg5Var = null;
                    g87Var3 = new g87((rg5[]) ql2.y1(arrayList3).toArray(new rg5[0]), (byte) 7);
                }
                this.y = sg5Var;
                this.z = sg5Var;
                this.x = true;
                return ual.y(sg5Var5, g87Var3, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
