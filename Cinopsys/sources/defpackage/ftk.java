package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public enum ftk {
    t("RESPONSE_CODE_UNSPECIFIED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF18("SERVICE_TIMEOUT"),
    /* JADX INFO: Fake field, exist only in values array */
    EF27("FEATURE_NOT_SUPPORTED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF36("SERVICE_DISCONNECTED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF45("OK"),
    /* JADX INFO: Fake field, exist only in values array */
    EF53("USER_CANCELED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF62("SERVICE_UNAVAILABLE"),
    /* JADX INFO: Fake field, exist only in values array */
    EF70("BILLING_UNAVAILABLE"),
    /* JADX INFO: Fake field, exist only in values array */
    EF79("ITEM_UNAVAILABLE"),
    /* JADX INFO: Fake field, exist only in values array */
    EF91("DEVELOPER_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF100("ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF109("ITEM_ALREADY_OWNED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF118("ITEM_NOT_OWNED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF132("EXPIRED_OFFER_TOKEN"),
    /* JADX INFO: Fake field, exist only in values array */
    EF145("NETWORK_ERROR");

    public static final i2d u;
    public final int q;

    static {
        iv ivVar = new iv();
        ivVar.b = new Object[8];
        ivVar.a = 0;
        for (ftk ftkVar : values()) {
            Integer numValueOf = Integer.valueOf(ftkVar.q);
            int i = ivVar.a + 1;
            Object[] objArrCopyOf = (Object[]) ivVar.b;
            int length = objArrCopyOf.length;
            int i2 = i << 1;
            if (i2 > length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, rqh.L(length, i2));
                ivVar.b = objArrCopyOf;
            }
            int i3 = ivVar.a;
            int i4 = i3 << 1;
            objArrCopyOf[i4] = numValueOf;
            objArrCopyOf[i4 + 1] = ftkVar;
            ivVar.a = i3 + 1;
        }
        ruk rukVar = (ruk) ivVar.c;
        if (rukVar != null) {
            throw rukVar.a();
        }
        i2d i2dVarC = i2d.c(ivVar.a, (Object[]) ivVar.b, ivVar);
        ruk rukVar2 = (ruk) ivVar.c;
        if (rukVar2 != null) {
            throw rukVar2.a();
        }
        u = i2dVarC;
    }

    ftk(String str) {
        this.q = i;
    }

    public static ftk a(int i) {
        Integer numValueOf = Integer.valueOf(i);
        i2d i2dVar = u;
        return !i2dVar.containsKey(numValueOf) ? t : (ftk) i2dVar.get(numValueOf);
    }
}
