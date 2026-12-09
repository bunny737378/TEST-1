package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class wpj extends ojg implements gt5 {
    public final /* synthetic */ List A;
    public final /* synthetic */ ArrayList B;
    public final /* synthetic */ gqj C;
    public final /* synthetic */ ArrayList D;
    public final /* synthetic */ String E;
    public gqj w;
    public Object x;
    public Iterator y;
    public byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wpj(List list, ArrayList arrayList, gqj gqjVar, ArrayList arrayList2, String str, ja3 ja3Var) {
        super(1, ja3Var);
        this.A = list;
        this.B = arrayList;
        this.C = gqjVar;
        this.D = arrayList2;
        this.E = str;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((wpj) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new wpj(this.A, this.B, this.C, this.D, this.E, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:35:0x00de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:? A[LOOP:0: B:27:0x00c2->B:37:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00b3, code lost:
    
        if (r0.g(r11, r10) != r6) goto L26;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r11) {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wpj.x(java.lang.Object):java.lang.Object");
    }
}
