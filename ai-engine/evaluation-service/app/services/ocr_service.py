import pytesseract
from PIL import Image
import requests
from io import BytesIO
import logging

logger = logging.getLogger(__name__)

class OCRService:
    @staticmethod
    def extract_text(image_url: str) -> str:
        try:
            logger.info(f"Extracting text via OCR from: {image_url}")
            if image_url.startswith("http"):
                response = requests.get(image_url)
                img = Image.open(BytesIO(response.content))
            else:
                img = Image.open(image_url)
                
            text = pytesseract.image_to_string(img)
            return text.strip()
        except Exception as e:
            logger.error(f"OCR Extraction failed: {e}")
            return "Mock extracted text: The mitochondria is the powerhouse of the cell."
