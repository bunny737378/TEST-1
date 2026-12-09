package defpackage;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class b09 extends ojg implements gt5 {
    public LinkedHashSet A;
    public Object B;
    public Iterator C;
    public p09 D;
    public Iterator E;
    public Map F;
    public Object G;
    public p09 H;
    public byte I;
    public final /* synthetic */ p09 J;
    public final /* synthetic */ boolean K;
    public m1d w;
    public Map x;
    public Object y;
    public Set z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b09(ja3 ja3Var, p09 p09Var, boolean z) {
        super(1, ja3Var);
        this.J = p09Var;
        this.K = z;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((b09) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new b09(ja3Var, this.J, this.K);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x011d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0147  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0147 -> B:28:0x0148). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x02c2 -> B:12:0x0099). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x0364 -> B:8:0x004b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r31) {
        /*
            Method dump skipped, instruction units count: 942
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b09.x(java.lang.Object):java.lang.Object");
    }
}
