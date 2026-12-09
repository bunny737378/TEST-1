package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class wt8 extends ojg implements gt5 {
    public Iterator A;
    public String B;
    public byte C;
    public ArrayList D;
    public ArrayList E;
    public Object F;
    public Object G;
    public Object H;
    public final /* synthetic */ Object I;
    public final /* synthetic */ Serializable J;
    public Object K;
    public Object L;
    public final /* synthetic */ byte w = 0;
    public Iterator x;
    public String y;
    public List z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wt8(ArrayList arrayList, p09 p09Var, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, ArrayList arrayList2, LinkedHashMap linkedHashMap3, ja3 ja3Var) {
        super(1, ja3Var);
        this.D = arrayList;
        this.I = p09Var;
        this.J = linkedHashMap;
        this.K = linkedHashMap2;
        this.E = arrayList2;
        this.L = linkedHashMap3;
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
        return ((wt8) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        Serializable serializable = this.J;
        Object obj = this.I;
        switch (b) {
            case 0:
                return new wt8((au8) this.H, (String) obj, (List) this.F, (String) serializable, ja3Var);
            default:
                return new wt8(this.D, (p09) obj, (LinkedHashMap) serializable, (LinkedHashMap) this.K, this.E, (LinkedHashMap) this.L, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:181:0x069c  */
    /* JADX WARN: Code duplicated, block: B:190:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:192:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:194:0x06d6  */
    /* JADX WARN: Code duplicated, block: B:196:0x06e4  */
    /* JADX WARN: Code duplicated, block: B:199:0x070e  */
    /* JADX WARN: Code duplicated, block: B:201:0x0746  */
    /* JADX WARN: Code duplicated, block: B:203:0x0749  */
    /* JADX WARN: Code duplicated, block: B:205:0x0750  */
    /* JADX WARN: Code duplicated, block: B:345:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:348:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:130:0x048b -> B:131:0x048e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:239:0x0809 -> B:240:0x0814). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x02d1 -> B:57:0x025b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r66) {
        /*
            Method dump skipped, instruction units count: 2248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wt8.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wt8(au8 au8Var, String str, List list, String str2, ja3 ja3Var) {
        super(1, ja3Var);
        this.H = au8Var;
        this.I = str;
        this.F = list;
        this.J = str2;
    }
}
