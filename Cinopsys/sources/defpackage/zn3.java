package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zn3 extends ojg implements ut5 {
    public Object A;
    public Object B;
    public Object C;
    public Object D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ byte w = 2;
    public Object x;
    public byte y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zn3(ContentResolver contentResolver, Uri uri, dbk dbkVar, rp1 rp1Var, Context context, ja3 ja3Var) {
        super(2, ja3Var);
        this.B = contentResolver;
        this.C = uri;
        this.D = dbkVar;
        this.z = rp1Var;
        this.E = context;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((zn3) v((ja3) obj2, obj)).x(woiVar);
            case 1:
                return ((zn3) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((zn3) v((ja3) obj2, (sg5) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.E;
        switch (b) {
            case 0:
                zn3 zn3Var = new zn3((List) this.B, (ArrayList) obj2, ja3Var);
                zn3Var.z = obj;
                return zn3Var;
            case 1:
                zn3 zn3Var2 = new zn3((s4a) this.D, (gt5) obj2, ja3Var);
                zn3Var2.z = obj;
                return zn3Var2;
            default:
                zn3 zn3Var3 = new zn3((ContentResolver) this.B, (Uri) this.C, (dbk) this.D, (rp1) this.z, (Context) obj2, ja3Var);
                zn3Var3.x = obj;
                return zn3Var3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:90:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:93:0x01db  */
    /* JADX WARN: Code duplicated, block: B:95:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:97:0x01fa  */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, t4a] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0082 -> B:17:0x004b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:95:0x01f5 -> B:96:0x01f6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:97:0x01fa -> B:86:0x01b1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 518
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zn3.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zn3(s4a s4aVar, gt5 gt5Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.D = s4aVar;
        this.E = gt5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zn3(List list, ArrayList arrayList, ja3 ja3Var) {
        super(2, ja3Var);
        this.B = list;
        this.E = arrayList;
    }
}
