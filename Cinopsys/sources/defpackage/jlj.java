package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class jlj extends ojg implements gt5 {
    public Iterator A;
    public int B;
    public byte C;
    public final /* synthetic */ List D;
    public final /* synthetic */ mlj E;
    public mlj w;
    public Iterator x;
    public String y;
    public List z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jlj(List list, mlj mljVar, ja3 ja3Var) {
        super(1, ja3Var);
        this.D = list;
        this.E = mljVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((jlj) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new jlj(this.D, this.E, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0117  */
    /* JADX WARN: Code duplicated, block: B:45:0x013c A[LOOP:0: B:43:0x0136->B:45:0x013c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:49:0x017b  */
    /* JADX WARN: Code duplicated, block: B:55:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:60:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:89:0x0292 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:? A[LOOP:1: B:47:0x0175->B:91:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x01b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x01a3 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x01d2 -> B:40:0x0111). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x0269 -> B:71:0x0223). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x027d -> B:82:0x027f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 682
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jlj.x(java.lang.Object):java.lang.Object");
    }
}
