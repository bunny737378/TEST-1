package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class r53 extends ika {
    public final /* synthetic */ byte c = 0;
    public final Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r53(String str) {
        super(Integer.valueOf(str.length()), "the predefined string ".concat(str));
        str.getClass();
        this.d = str;
    }

    @Override // defpackage.ika
    public final kka a(sa3 sa3Var, CharSequence charSequence, int i, int i2) {
        byte b = this.c;
        Object obj = this.d;
        charSequence.getClass();
        switch (b) {
            case 0:
                String str = (String) obj;
                if (e77.i(charSequence.subSequence(i, i2).toString(), str)) {
                    return null;
                }
                return new zdl(str, (byte) 2);
            default:
                int i3 = i2 - i;
                if (i3 < 1) {
                    return new xx6(1, (byte) 2);
                }
                if (i3 > 9) {
                    return new xx6(9, (byte) 3);
                }
                nfc nfcVar = (nfc) obj;
                int iCharAt = 0;
                while (i < i2) {
                    iCharAt = (iCharAt * 10) + (charSequence.charAt(i) - '0');
                    i++;
                }
                Object objI = nfcVar.i(sa3Var, new fv3(iCharAt, i3));
                if (objI != null) {
                    return new jka(objI);
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r53(nfc nfcVar, String str) {
        super(null, str);
        nfcVar.getClass();
        str.getClass();
        this.d = nfcVar;
    }
}
