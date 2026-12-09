package j$.time.temporal;

import j$.time.DateTimeException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-46bc6fe1e2735a28e8252689524a6edbbdca3d98bc1e3eff23de6a6ca0fecdb7 */
/* JADX INFO: loaded from: classes4.dex */
public interface TemporalAccessor {
    default Object e(TemporalQuery temporalQuery) {
        if (temporalQuery == n.a || temporalQuery == n.b || temporalQuery == n.c) {
            return null;
        }
        return temporalQuery.queryFrom(this);
    }

    default int h(TemporalField temporalField) {
        p pVarK = k(temporalField);
        if (!pVarK.d()) {
            throw new o("Invalid field " + temporalField + " for get() method, use getLong() instead");
        }
        long j = j(temporalField);
        if (pVarK.e(j)) {
            return (int) j;
        }
        throw new DateTimeException("Invalid value for " + temporalField + " (valid values " + pVarK + "): " + j);
    }

    boolean i(TemporalField temporalField);

    long j(TemporalField temporalField);

    default p k(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            Objects.requireNonNull(temporalField, "field");
            return temporalField.B(this);
        }
        if (i(temporalField)) {
            return ((ChronoField) temporalField).b;
        }
        throw new o(j$.time.c.a("Unsupported field: ", temporalField));
    }
}
