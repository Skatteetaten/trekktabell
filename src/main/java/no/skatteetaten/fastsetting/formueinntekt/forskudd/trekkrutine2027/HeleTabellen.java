package no.skatteetaten.fastsetting.formueinntekt.forskudd.trekkrutine2027;

import java.math.BigDecimal;
import java.util.Map;

public record HeleTabellen(Map<Long, Long> alleTrekk, BigDecimal overskytendeProsent) {

}

