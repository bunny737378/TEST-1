package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class m59 extends ojg implements gt5 {
    public Iterator A;
    public byte B;
    public final /* synthetic */ w59 C;
    public final /* synthetic */ String D;
    public final /* synthetic */ g79 E;
    public final /* synthetic */ Map F;
    public final /* synthetic */ LinkedHashMap G;
    public final /* synthetic */ byte w;
    public w59 x;
    public String y;
    public Map z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m59(w59 w59Var, String str, g79 g79Var, Map map, LinkedHashMap linkedHashMap, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.C = w59Var;
        this.D = str;
        this.E = g79Var;
        this.F = map;
        this.G = linkedHashMap;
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
        return ((m59) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new m59(this.C, this.D, this.E, this.F, this.G, ja3Var, (byte) 0);
            default:
                return new m59(this.C, this.D, this.E, this.F, this.G, ja3Var, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:42:0x0108  */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x011a -> B:45:0x011c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m59.x(java.lang.Object):java.lang.Object");
    }
}
