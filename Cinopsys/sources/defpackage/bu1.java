package defpackage;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class bu1 {
    public static final String c;
    public static final Set d;
    public static final bu1 e;
    public static final bu1 f;
    public final String a;
    public final String b;

    static {
        String strZ = nal.z("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        c = strZ;
        String strZ2 = nal.z("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        String strZ3 = nal.z("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        d = Collections.unmodifiableSet(new HashSet(Arrays.asList(new bq4("proto"), new bq4("json"))));
        e = new bu1(strZ, null);
        f = new bu1(strZ2, strZ3);
    }

    public bu1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static bu1 a(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            ds.i("Version marker missing from extras");
            return null;
        }
        String[] strArrSplit = str.substring(2).split("\\Q\\\\E", 2);
        if (strArrSplit.length != 2) {
            ds.i("Extra is not a valid encoded LegacyFlgDestination");
            return null;
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            ds.i("Missing endpoint in CCTDestination extras");
            return null;
        }
        String str3 = strArrSplit[1];
        return new bu1(str2, str3.isEmpty() ? null : str3);
    }
}
