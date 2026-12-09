package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class stg extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ short B;
    public /* synthetic */ Object w;
    public final /* synthetic */ String x;
    public final /* synthetic */ List y;
    public final /* synthetic */ utg z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public stg(String str, List list, utg utgVar, int i, int i2, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = str;
        this.y = list;
        this.z = utgVar;
        this.A = i;
        this.B = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((stg) v((ja3) obj2, (bjd) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        stg stgVar = new stg(this.x, this.y, this.z, this.A, this.B, ja3Var);
        stgVar.w = obj;
        return stgVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.w;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0(this.x);
        try {
            Iterator it = this.y.iterator();
            int i = 1;
            while (it.hasNext()) {
                jjdVarF0.A(i, hi2.l((rmg) it.next()));
                i++;
            }
            jjdVarF0.e(this.A + 1, this.B);
            int iP = dtk.p(jjdVarF0, "id");
            int iP2 = dtk.p(jjdVarF0, "operation_type");
            int iP3 = dtk.p(jjdVarF0, "media_type");
            int iP4 = dtk.p(jjdVarF0, "backend_id");
            int iP5 = dtk.p(jjdVarF0, "season_number");
            int iP6 = dtk.p(jjdVarF0, "episode_number");
            int iP7 = dtk.p(jjdVarF0, "payload");
            int iP8 = dtk.p(jjdVarF0, "rated_at");
            int iP9 = dtk.p(jjdVarF0, "listed_at");
            int iP10 = dtk.p(jjdVarF0, "watched_at");
            int iP11 = dtk.p(jjdVarF0, "created_at");
            int iP12 = dtk.p(jjdVarF0, "retry_count");
            int iP13 = dtk.p(jjdVarF0, "last_error");
            int iP14 = dtk.p(jjdVarF0, "hidden_section");
            int iP15 = dtk.p(jjdVarF0, "note_text");
            int iP16 = dtk.p(jjdVarF0, "backend_note_id");
            int iP17 = dtk.p(jjdVarF0, "owner_slug");
            int iP18 = dtk.p(jjdVarF0, "is_rewatch");
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                long j = jjdVarF0.getLong(iP);
                rmg rmgVarQ = hi2.q(jjdVarF0.L(iP2));
                wh9 wh9VarO = hi2.o(jjdVarF0.L(iP3));
                String strL = jjdVarF0.L(iP4);
                Integer num = jjdVarF0.isNull(iP5) ? null : new Integer((int) jjdVarF0.getLong(iP5));
                Integer num2 = jjdVarF0.isNull(iP6) ? null : new Integer((int) jjdVarF0.getLong(iP6));
                String strL2 = jjdVarF0.isNull(iP7) ? null : jjdVarF0.L(iP7);
                String strL3 = jjdVarF0.isNull(iP8) ? null : jjdVarF0.L(iP8);
                String strL4 = jjdVarF0.isNull(iP9) ? null : jjdVarF0.L(iP9);
                String strL5 = jjdVarF0.isNull(iP10) ? null : jjdVarF0.L(iP10);
                long j2 = jjdVarF0.getLong(iP11);
                int i2 = (int) jjdVarF0.getLong(iP12);
                String strL6 = jjdVarF0.isNull(iP13) ? null : jjdVarF0.L(iP13);
                String strL7 = jjdVarF0.isNull(iP14) ? null : jjdVarF0.L(iP14);
                int i3 = iP15;
                String strL8 = jjdVarF0.isNull(i3) ? null : jjdVarF0.L(i3);
                int i4 = iP;
                int i5 = iP16;
                String strL9 = jjdVarF0.isNull(i5) ? null : jjdVarF0.L(i5);
                iP16 = i5;
                int i6 = iP17;
                String strL10 = jjdVarF0.isNull(i6) ? null : jjdVarF0.L(i6);
                iP17 = i6;
                int i7 = iP18;
                arrayList.add(new vtg(j, rmgVarQ, wh9VarO, strL, num, num2, strL2, strL3, strL4, strL5, j2, i2, strL6, strL7, strL8, strL9, strL10, ((int) jjdVarF0.getLong(i7)) != 0));
                iP = i4;
                iP15 = i3;
                iP18 = i7;
                iP3 = iP3;
                iP4 = iP4;
            }
            return arrayList;
        } finally {
            jjdVarF0.close();
        }
    }
}
