package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class gd6 extends ojg implements ut5 {
    public final /* synthetic */ wh9 A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ vd6 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gd6(vd6 vd6Var, wh9 wh9Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = vd6Var;
        this.A = wh9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        List list = (List) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((gd6) v(ja3Var, list)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        wh9 wh9Var = this.A;
        vd6 vd6Var = this.z;
        switch (b) {
            case 0:
                gd6 gd6Var = new gd6(vd6Var, wh9Var, ja3Var, (byte) 0);
                gd6Var.y = obj;
                return gd6Var;
            default:
                gd6 gd6Var2 = new gd6(vd6Var, wh9Var, ja3Var, (byte) 1);
                gd6Var2.y = obj;
                return gd6Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        vd6 vd6Var = this.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                List list = (List) this.y;
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    sc6 sc6Var = vd6Var.b;
                    this.y = null;
                    this.x = true;
                    sc6Var.getClass();
                    StringBuilder sb = new StringBuilder();
                    sb.append("\n        UPDATE hidden_items\n        SET rating = (SELECT s.rating FROM shows s WHERE s.backend_id = hidden_items.backend_id)\n        WHERE backend_id IN (");
                    int size = list.size();
                    qgl.h(size, sb);
                    sb.append(")");
                    sb.append("\n");
                    sb.append("          AND media_type = ");
                    tb2.A(sb, "?", "\n", "          AND rating IS NULL", "\n");
                    if (leg.M0(this, new rc6(bjb.t(sb, "          AND EXISTS (SELECT 1 FROM shows s WHERE s.backend_id = hidden_items.backend_id AND s.rating IS NOT NULL)", "\n", "    "), list, size, sc6Var, this.A, null), sc6Var.a, false, true) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return mp4.q;
            default:
                List list2 = (List) this.y;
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
                sc6 sc6Var2 = vd6Var.b;
                this.y = null;
                this.x = true;
                sc6Var2.getClass();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("\n        SELECT DISTINCT h.backend_id FROM hidden_items h\n        LEFT JOIN shows s ON h.backend_id = s.backend_id\n        WHERE h.backend_id IN (");
                int size2 = list2.size();
                qgl.h(size2, sb2);
                sb2.append(")");
                sb2.append("\n");
                sb2.append("          AND h.media_type = ");
                tb2.A(sb2, "?", "\n", "          AND h.rating IS NULL", "\n");
                Object objM0 = leg.M0(this, new nc6(bjb.t(sb2, "          AND (s.backend_id IS NULL OR s.rating IS NULL)", "\n", "    "), list2, size2, sc6Var2, this.A, null, (byte) 0), sc6Var2.a, true, false);
                return objM0 == jc3Var ? jc3Var : objM0;
        }
    }
}
