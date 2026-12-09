package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class i18 extends ojg implements ut5 {
    public Object A;
    public Object B;
    public Object C;
    public Object D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ byte w = 0;
    public boolean x;
    public Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i18(yr2 yr2Var, Long l, mzf mzfVar, e4a e4aVar, wgi wgiVar, Context context, String str, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = yr2Var;
        this.B = l;
        this.C = mzfVar;
        this.z = e4aVar;
        this.D = wgiVar;
        this.E = context;
        this.y = str;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((i18) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                return ((i18) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 2:
                return ((i18) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 3:
                return ((i18) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 4:
                return ((i18) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 5:
                return ((i18) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((i18) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.E;
        Object obj3 = this.z;
        switch (b) {
            case 0:
                return new i18((d28) this.C, (ArrayList) obj2, (String) obj3, ja3Var);
            case 1:
                return new i18((wt5) this.A, (String) this.y, (ypa) this.B, (elb) this.C, (Context) this.D, (String) obj3, (e4a) obj2, ja3Var);
            case 2:
                return new i18((igb) this.A, (String) this.y, (ut5) this.B, (ut5) this.C, (gt5) obj3, (Context) this.D, (e4a) obj2, ja3Var);
            case 3:
                return new i18((igb) this.A, (gc5) this.B, (Context) this.C, (a6a) this.y, (ut5) obj3, (ut5) this.D, (e4a) obj2, ja3Var);
            case 4:
                i18 i18Var = new i18((String) this.y, (String) obj3, (String) this.C, (String) this.D, (String) obj2, ja3Var);
                i18Var.B = obj;
                return i18Var;
            case 5:
                return new i18((yr2) this.A, (Long) this.B, (mzf) this.C, (e4a) obj3, (wgi) this.D, (Context) obj2, (String) this.y, ja3Var);
            default:
                return new i18((gqj) obj3, (sv2) this.D, (j1d) obj2, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:149:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:151:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:154:0x03e1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:150:0x03d6 -> B:152:0x03db). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r84) {
        /*
            Method dump skipped, instruction units count: 1176
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i18.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i18(wt5 wt5Var, String str, ypa ypaVar, elb elbVar, Context context, String str2, e4a e4aVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = wt5Var;
        this.y = str;
        this.B = ypaVar;
        this.C = elbVar;
        this.D = context;
        this.z = str2;
        this.E = e4aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i18(d28 d28Var, ArrayList arrayList, String str, ja3 ja3Var) {
        super(2, ja3Var);
        this.C = d28Var;
        this.E = arrayList;
        this.z = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i18(igb igbVar, gc5 gc5Var, Context context, a6a a6aVar, ut5 ut5Var, ut5 ut5Var2, e4a e4aVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = igbVar;
        this.B = gc5Var;
        this.C = context;
        this.y = a6aVar;
        this.z = ut5Var;
        this.D = ut5Var2;
        this.E = e4aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i18(igb igbVar, String str, ut5 ut5Var, ut5 ut5Var2, gt5 gt5Var, Context context, e4a e4aVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = igbVar;
        this.y = str;
        this.B = ut5Var;
        this.C = ut5Var2;
        this.z = gt5Var;
        this.D = context;
        this.E = e4aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i18(gqj gqjVar, sv2 sv2Var, j1d j1dVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = gqjVar;
        this.D = sv2Var;
        this.E = j1dVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i18(String str, String str2, String str3, String str4, String str5, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = str;
        this.z = str2;
        this.C = str3;
        this.D = str4;
        this.E = str5;
    }
}
