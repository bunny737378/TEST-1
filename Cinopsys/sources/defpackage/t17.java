package defpackage;

import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t17 implements Function {
    public final /* synthetic */ byte a;

    public /* synthetic */ t17(byte b) {
        this.a = b;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.a) {
            case 0:
                return new ArrayList();
            case 1:
                ncd ncdVar = (ncd) obj;
                String str = ncdVar.a;
                int i = ncdVar.b;
                String str2 = ncdVar.c;
                String str3 = ncdVar.d;
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append(",");
                sb.append(i);
                sb.append(",");
                sb.append(str2);
                return tb2.q(sb, ",", str3);
            case 2:
                String[] strArrSplit = ((String) obj).split(",");
                if (strArrSplit.length >= 4) {
                    Object[] objArr = {String.valueOf(8), String.valueOf(7)};
                    HashSet hashSet = new HashSet(2);
                    for (int i2 = 0; i2 < 2; i2++) {
                        Object obj2 = objArr[i2];
                        Objects.requireNonNull(obj2);
                        if (!hashSet.add(obj2)) {
                            ds.i(bjb.o("duplicate element: ", obj2));
                            return null;
                        }
                    }
                    if (Collections.unmodifiableSet(hashSet).contains(strArrSplit[1])) {
                        try {
                            String str4 = strArrSplit[0];
                            int i3 = Integer.parseInt(strArrSplit[1]);
                            String str5 = strArrSplit[2];
                            String str6 = (String) Arrays.stream(strArrSplit).skip(3L).collect(Collectors.joining(","));
                            return Optional.of(str5.equals("null") ? new ncd(i3, str4, str6) : new ncd(i3, str4, str5, str6));
                        } catch (NumberFormatException e) {
                            Log.e("FirebaseCrashlytics", "Malformed line; ", e);
                            return Optional.empty();
                        }
                    }
                }
                return Optional.empty();
            case 3:
                Optional optional = (Optional) obj;
                return optional.isPresent() ? Stream.of(optional.get()) : Stream.empty();
            case 4:
                Map.Entry entry = (Map.Entry) obj;
                return String.format("%s=%s", entry.getKey(), entry.getValue());
            default:
                return ((File) obj).getName();
        }
    }
}
