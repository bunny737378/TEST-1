package defpackage;

import java.util.Locale;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class mr9 {
    public final jr9 a;
    public final zq9 b;
    public final fc0 c;
    public final ha7 d;
    public final ef8 e;
    public final v4a f;

    public mr9(jr9 jr9Var, zq9 zq9Var, fc0 fc0Var, ha7 ha7Var) {
        jr9Var.getClass();
        zq9Var.getClass();
        fc0Var.getClass();
        ha7Var.getClass();
        this.a = jr9Var;
        this.b = zq9Var;
        this.c = fc0Var;
        this.d = ha7Var;
        this.e = new ef8("ModerationReporter");
        this.f = new v4a();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0086 A[Catch: all -> 0x015b, TRY_LEAVE, TryCatch #4 {all -> 0x015b, blocks: (B:31:0x0080, B:33:0x0086, B:38:0x00a5, B:41:0x00ab, B:43:0x00af, B:46:0x00bf, B:75:0x014f, B:77:0x0156, B:37:0x009f, B:16:0x0046, B:19:0x004c, B:30:0x0079, B:28:0x006c, B:34:0x008d), top: B:85:0x002e, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:43:0x00af A[Catch: all -> 0x015b, TRY_LEAVE, TryCatch #4 {all -> 0x015b, blocks: (B:31:0x0080, B:33:0x0086, B:38:0x00a5, B:41:0x00ab, B:43:0x00af, B:46:0x00bf, B:75:0x014f, B:77:0x0156, B:37:0x009f, B:16:0x0046, B:19:0x004c, B:30:0x0079, B:28:0x006c, B:34:0x008d), top: B:85:0x002e, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:52:0x00de A[Catch: all -> 0x0145, TryCatch #2 {all -> 0x0145, blocks: (B:13:0x003d, B:49:0x00d4, B:50:0x00d6, B:52:0x00de, B:61:0x00fb, B:65:0x0128), top: B:83:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:64:0x0124  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:88:0x00bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00ce -> B:49:0x00d4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(defpackage.la3 r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr9.a(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    public final Object b(oq9 oq9Var, la3 la3Var) throws Throwable {
        lr9 lr9Var;
        if (la3Var instanceof lr9) {
            lr9Var = (lr9) la3Var;
            int i = lr9Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                lr9Var.x = i - Integer.MIN_VALUE;
            } else {
                lr9Var = new lr9(this, la3Var);
            }
        } else {
            lr9Var = new lr9(this, la3Var);
        }
        Object obj = lr9Var.v;
        int i2 = lr9Var.x;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(obj);
                if (this.a.b) {
                    zq9 zq9Var = this.b;
                    String strC = this.d.c(fr9.Companion.serializer(), c(oq9Var));
                    lr9Var.x = 1;
                    if (zq9Var.b(strC, lr9Var) != jc3Var) {
                    }
                }
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
            lr9Var.x = 2;
            this = a(lr9Var);
            return this == jc3Var ? jc3Var : woiVar;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.X0(this.e.a, e2, "could not store a report", true);
            return woiVar;
        }
    }

    public final fr9 c(oq9 oq9Var) {
        String str = oq9Var.a.q;
        String str2 = oq9Var.b;
        String str3 = w9d.a;
        this.c.getClass();
        String str4 = w9d.a;
        String str5 = !xcg.X0(str4) ? str4 : null;
        String upperCase = jz1.x().toUpperCase(Locale.ROOT);
        upperCase.getClass();
        return new fr9(str, str2, str5, upperCase.length() == 2 ? upperCase : null, oq9Var.c, oq9Var.d);
    }
}
