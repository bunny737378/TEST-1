package defpackage;

import j$.time.DateTimeException;

/* JADX INFO: loaded from: classes3.dex */
public final class pt3 extends IllegalArgumentException {
    public pt3(String str, int i, byte b) {
        str.getClass();
        switch (b) {
            case 2:
                StringBuilder sb = new StringBuilder("Header value '");
                sb.append(str);
                sb.append("' contains illegal character '");
                sb.append(str.charAt(i));
                sb.append("' (code ");
                super(cg5.o(sb, str.charAt(i) & 255, ')'));
                break;
            default:
                StringBuilder sb2 = new StringBuilder("Header name '");
                sb2.append(str);
                sb2.append("' contains illegal character '");
                sb2.append(str.charAt(i));
                sb2.append("' (code ");
                super(cg5.o(sb2, str.charAt(i) & 255, ')'));
                break;
        }
    }

    public /* synthetic */ pt3(DateTimeException dateTimeException) {
        super(dateTimeException);
    }

    public pt3(kg2 kg2Var, kg2 kg2Var2) {
        super("Serializer for " + kg2Var2 + " already registered in the scope of " + kg2Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pt3(String str) {
        super("Header(s) " + str + " are controlled by the engine and cannot be set explicitly");
        str.getClass();
    }

    public /* synthetic */ pt3(String str, boolean z) {
        super(str);
    }
}
