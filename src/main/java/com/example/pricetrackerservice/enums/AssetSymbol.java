package com.example.pricetrackerservice.enums;

public enum AssetSymbol {
    XRP("XRPUSDT", "ripple"),
    SOL("SOLUSDT", "solana"),
    BTC("BTCUSDT", "bitcoin"),
    ETH("ETHUSDT", "ethereum");

    private final String binanceSymbol;
    private final String coinGeckoId;

    AssetSymbol(String binanceSymbol, String coinGeckoId) {
        this.binanceSymbol = binanceSymbol;
        this.coinGeckoId = coinGeckoId;
    }

    public String getBinanceSymbol() {
        return binanceSymbol;
    }

    public String getCoinGeckoId() {
        return coinGeckoId;
    }
}
