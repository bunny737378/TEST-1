package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public abstract class to6 {
    public static final Set a = ze0.f1(new Character[]{'/', '?', '#', '@'});

    static {
        List list = su7.b;
        h8e.o(bn1.O("HTTP/1.0", "HTTP/1.1"), new p60((byte) 4), new nz((byte) 12));
    }

    public static final void a(CharSequence charSequence, char c) {
        throw new uh2("Character with code " + (c & 255) + " is not allowed in header names, \n" + ((Object) charSequence), (byte) 5);
    }

    public static final int b(n42 n42Var, wpc wpcVar) {
        int i = wpcVar.u;
        for (int i2 = wpcVar.t; i2 < i; i2++) {
            char cCharAt = n42Var.charAt(i2);
            if (cCharAt == ':' && i2 != wpcVar.t) {
                wpcVar.t = i2 + 1;
                return i2;
            }
            if (e77.s(cCharAt, 32) <= 0 || xcg.L0("\"(),/:;<=>?@[\\]{}", cCharAt)) {
                int i3 = wpcVar.t;
                if (cCharAt == ':') {
                    throw new uh2("Empty header names are not allowed as per RFC7230.", (byte) 5);
                }
                if (i2 == i3) {
                    throw new uh2("Multiline headers via line folding is not supported since it is deprecated as per RFC7230.", (byte) 5);
                }
                a(n42Var, cCharAt);
                throw null;
            }
        }
        throw new uh2("No colon in HTTP header in " + n42Var.subSequence(wpcVar.t, wpcVar.u).toString() + " in builder: \n" + ((Object) n42Var), (byte) 5);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0067 A[Catch: all -> 0x00d8, TryCatch #0 {all -> 0x00d8, blocks: (B:12:0x002a, B:21:0x005b, B:23:0x0067, B:25:0x006b, B:29:0x0078, B:31:0x0082, B:37:0x0094, B:46:0x00a8, B:47:0x00ab, B:48:0x00ac, B:49:0x00af, B:52:0x00bc, B:17:0x0044, B:50:0x00b6, B:51:0x00b9, B:53:0x00c4, B:54:0x00cb, B:55:0x00cc, B:57:0x00d4), top: B:62:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:25:0x006b A[Catch: all -> 0x00d8, TryCatch #0 {all -> 0x00d8, blocks: (B:12:0x002a, B:21:0x005b, B:23:0x0067, B:25:0x006b, B:29:0x0078, B:31:0x0082, B:37:0x0094, B:46:0x00a8, B:47:0x00ab, B:48:0x00ac, B:49:0x00af, B:52:0x00bc, B:17:0x0044, B:50:0x00b6, B:51:0x00b9, B:53:0x00c4, B:54:0x00cb, B:55:0x00cc, B:57:0x00d4), top: B:62:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0074  */
    /* JADX WARN: Code duplicated, block: B:29:0x0078 A[Catch: all -> 0x00d8, TryCatch #0 {all -> 0x00d8, blocks: (B:12:0x002a, B:21:0x005b, B:23:0x0067, B:25:0x006b, B:29:0x0078, B:31:0x0082, B:37:0x0094, B:46:0x00a8, B:47:0x00ab, B:48:0x00ac, B:49:0x00af, B:52:0x00bc, B:17:0x0044, B:50:0x00b6, B:51:0x00b9, B:53:0x00c4, B:54:0x00cb, B:55:0x00cc, B:57:0x00d4), top: B:62:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0082 A[Catch: all -> 0x00d8, TryCatch #0 {all -> 0x00d8, blocks: (B:12:0x002a, B:21:0x005b, B:23:0x0067, B:25:0x006b, B:29:0x0078, B:31:0x0082, B:37:0x0094, B:46:0x00a8, B:47:0x00ab, B:48:0x00ac, B:49:0x00af, B:52:0x00bc, B:17:0x0044, B:50:0x00b6, B:51:0x00b9, B:53:0x00c4, B:54:0x00cb, B:55:0x00cc, B:57:0x00d4), top: B:62:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:33:0x008c  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00b6 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0058 -> B:21:0x005b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(defpackage.zs1 r12, defpackage.n42 r13, defpackage.wpc r14, defpackage.la3 r15) {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.to6.c(zs1, n42, wpc, la3):java.lang.Object");
    }

    public static final void d(l42 l42Var) {
        if (xcg.O0(l42Var, ":")) {
            throw new uh2("Host header with ':' should contains port: " + ((Object) l42Var), (byte) 5);
        }
        for (int i = 0; i < l42Var.length(); i++) {
            Character chValueOf = Character.valueOf(l42Var.charAt(i));
            Set set = a;
            if (set.contains(chValueOf)) {
                throw new uh2("Host cannot contain any of the following symbols: " + set, (byte) 5);
            }
        }
    }
}
