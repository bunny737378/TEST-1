package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class yhe extends ojg implements vt5 {
    public final /* synthetic */ kie A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ sg5 y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yhe(byte b, ja3 ja3Var, kie kieVar) {
        super(3, ja3Var);
        this.w = b;
        this.A = kieVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        kie kieVar = this.A;
        sg5 sg5Var = (sg5) obj;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                yhe yheVar = new yhe((byte) 0, ja3Var, kieVar);
                yheVar.y = sg5Var;
                yheVar.z = obj2;
                return yheVar.x(woiVar);
            case 1:
                yhe yheVar2 = new yhe((byte) 1, ja3Var, kieVar);
                yheVar2.y = sg5Var;
                yheVar2.z = obj2;
                return yheVar2.x(woiVar);
            case 2:
                yhe yheVar3 = new yhe((byte) 2, ja3Var, kieVar);
                yheVar3.y = sg5Var;
                yheVar3.z = obj2;
                return yheVar3.x(woiVar);
            default:
                yhe yheVar4 = new yhe((byte) 3, ja3Var, kieVar);
                yheVar4.y = sg5Var;
                yheVar4.z = obj2;
                return yheVar4.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        int i = 2;
        woi woiVar = woi.a;
        kie kieVar = this.A;
        jc3 jc3Var = jc3.q;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                gui guiVar = kieVar.P;
                sg5 sg5Var = this.y;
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
                rg5 ba0Var = ((wv0) obj2) != wv0.u ? new ba0(null, (byte) 7) : bv3.o(guiVar.b(), guiVar.a(), jn4.D(kieVar.R.a, new String[]{"local_lists"}, new p90(i, ja3Var, (byte) 14)), bv3.o(kieVar.S.o(), jn4.D(kieVar.T.a, new String[]{"shows"}, new tse(2, null, (byte) 7)), jn4.D(kieVar.Q.a, new String[]{"favourite_items"}, new p90(i, ja3Var, (byte) 11)), new ba0(new ij0(kieVar, ja3Var, (byte) 8), (byte) 11), new vhe(5, null)), new whe(kieVar, null));
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var, ba0Var, this) == jc3Var ? jc3Var : woiVar;
            case 1:
                sg5 sg5Var2 = this.y;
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
                c83 c83VarD = jn4.D(kieVar.u.a, new String[]{"sync_queue"}, new tse(2, null, (byte) 15));
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var2, c83VarD, this) == jc3Var ? jc3Var : woiVar;
            case 2:
                sg5 sg5Var3 = this.y;
                Object obj4 = this.z;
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
                utg utgVar = kieVar.u;
                ArrayList arrayList = xtg.b;
                utgVar.getClass();
                arrayList.getClass();
                StringBuilder sb = new StringBuilder();
                sb.append("\n        SELECT operation_type AS operationType, last_error AS lastError, retry_count AS retryCount\n        FROM sync_queue\n        WHERE last_error IS NOT NULL AND last_error != ''\n        ORDER BY (CASE WHEN last_error IN (");
                qgl.h(arrayList.size(), sb);
                sb.append(") THEN 0 ELSE 1 END), retry_count DESC, created_at DESC");
                sb.append("\n");
                sb.append("        LIMIT 1");
                c83 c83VarD2 = jn4.D(utgVar.a, new String[]{"sync_queue"}, new oc6(tb2.q(sb, "\n", "    "), arrayList, utgVar, null, (byte) 3));
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var3, c83VarD2, this) == jc3Var ? jc3Var : woiVar;
            default:
                sg5 sg5Var4 = this.y;
                Object obj5 = this.z;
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
                jog jogVarF = kieVar.l.F((wv0) obj5);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var4, jogVarF, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
