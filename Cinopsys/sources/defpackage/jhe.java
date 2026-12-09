package defpackage;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public abstract class jhe {
    public static final z1d a = new z1d("\\p{Mn}+");
    public static final char[] b = {' ', '\t', '\n', '/', '-', ',', '.', '(', ')', '&'};

    public static Integer a(int i, String str, List list) {
        Integer numValueOf;
        Iterator it = list.iterator();
        Integer num = null;
        while (it.hasNext()) {
            String str2 = (String) it.next();
            int i2 = 0;
            if (edg.E0(str2, str, false)) {
                numValueOf = Integer.valueOf(i + 50);
            } else if (xcg.K0(str2, str, false)) {
                numValueOf = Integer.valueOf(i);
            } else if (str.length() < 4) {
                numValueOf = null;
            } else {
                if (!str.equals(str2)) {
                    int length = str.length();
                    int length2 = str2.length();
                    if (Math.abs(length - length2) <= 1) {
                        int i3 = length + 1;
                        int[][] iArr = new int[i3][];
                        for (int i4 = 0; i4 < i3; i4++) {
                            iArr[i4] = new int[length2 + 1];
                        }
                        if (length >= 0) {
                            int i5 = 0;
                            while (true) {
                                iArr[i5][0] = i5;
                                if (i5 == length) {
                                    break;
                                }
                                i5++;
                            }
                        }
                        if (length2 >= 0) {
                            int i6 = 0;
                            while (true) {
                                iArr[0][i6] = i6;
                                if (i6 == length2) {
                                    break;
                                }
                                i6++;
                            }
                        }
                        if (1 <= length) {
                            int i7 = 1;
                            while (true) {
                                if (1 <= length2) {
                                    int i8 = 1;
                                    while (true) {
                                        int i9 = i7 - 1;
                                        int i10 = i8 - 1;
                                        int i11 = str.charAt(i9) == str2.charAt(i10) ? i2 : 1;
                                        int[] iArr2 = iArr[i7];
                                        int[] iArr3 = iArr[i9];
                                        iArr2[i8] = Math.min(iArr3[i8] + 1, Math.min(iArr2[i10] + 1, iArr3[i10] + i11));
                                        if (i7 > 1 && i8 > 1) {
                                            int i12 = i8 - 2;
                                            if (str.charAt(i9) == str2.charAt(i12)) {
                                                int i13 = i7 - 2;
                                                if (str.charAt(i13) == str2.charAt(i10)) {
                                                    int[] iArr4 = iArr[i7];
                                                    iArr4[i8] = Math.min(iArr4[i8], iArr[i13][i12] + 1);
                                                }
                                            }
                                        }
                                        if (i8 == length2) {
                                            break;
                                        }
                                        i8++;
                                        i2 = 0;
                                    }
                                }
                                if (i7 == length) {
                                    break;
                                }
                                i7++;
                                i2 = 0;
                            }
                        }
                        if (iArr[length][length2] <= 1) {
                        }
                    }
                    numValueOf = null;
                }
                numValueOf = Integer.valueOf(i - 50);
            }
            if (numValueOf != null && (num == null || numValueOf.intValue() > num.intValue())) {
                num = numValueOf;
            }
        }
        return num;
    }

    public static ArrayList b(String str) {
        str.getClass();
        String strNormalize = Normalizer.normalize(str, Normalizer.Form.NFD);
        strNormalize.getClass();
        String lowerCase = a.g(strNormalize, "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String string = xcg.y1(lowerCase).toString();
        char[] cArr = b;
        List listL1 = xcg.l1(string, Arrays.copyOf(cArr, cArr.length), 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listL1) {
            if (!xcg.X0((String) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
