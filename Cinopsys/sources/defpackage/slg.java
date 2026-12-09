package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class slg extends ojg implements gt5 {
    public Iterator A;
    public vtg B;
    public Integer C;
    public Integer D;
    public byte E;
    public final /* synthetic */ List F;
    public final /* synthetic */ Set G;
    public final /* synthetic */ kmg H;
    public final /* synthetic */ ArrayList I;
    public final /* synthetic */ ArrayList J;
    public Set w;
    public kmg x;
    public ArrayList y;
    public ArrayList z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public slg(List list, Set set, kmg kmgVar, ArrayList arrayList, ArrayList arrayList2, ja3 ja3Var) {
        super(1, ja3Var);
        this.F = list;
        this.G = set;
        this.H = kmgVar;
        this.I = arrayList;
        this.J = arrayList2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((slg) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new slg(this.F, this.G, this.H, this.I, this.J, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0068  */
    /* JADX WARN: Code duplicated, block: B:15:0x007b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0084 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:23:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:25:0x00d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:34:0x0144  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0119 -> B:31:0x011d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0146 -> B:11:0x0062). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:17:0x0084
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.slg.x(java.lang.Object):java.lang.Object");
    }
}
